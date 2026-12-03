//JAVA 21
//DEPS org.yaml:snakeyaml:2.5

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.error.YAMLException;

class ValidateSkills {

    private static final Pattern FRONTMATTER = Pattern.compile(
            "\\A---\\R(.*?)\\R---\\R(.*)\\z", Pattern.DOTALL);
    private static final Pattern NAME = Pattern.compile("[a-z0-9]+(?:-[a-z0-9]+)*");
    private static final Pattern INLINE_LINK = Pattern.compile("\\]\\(([^\\s)]+)\\)");

    public static void main(String[] args) throws Exception {
        final Path skills = Path.of(args.length == 0 ? "skills" : args[0]);
        final var options = new LoaderOptions();
        options.setAllowDuplicateKeys(false);
        final var yaml = new Yaml(new SafeConstructor(options));
        final Map<String, Path> seen = new HashMap<>();

        try (var paths = Files.walk(skills)) {
            for (final Path manifest : paths.filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().equals("SKILL.md"))
                    .sorted().toList()) {
                validate(manifest, yaml, seen);
            }
        }
        if (seen.isEmpty()) {
            throw invalid(skills, "no skills found");
        }
        System.out.printf("Validated %d skills%n", seen.size());
    }

    private static void validate(Path manifest, Yaml yaml, Map<String, Path> seen) throws Exception {
        final var frontmatter = FRONTMATTER.matcher(Files.readString(manifest));
        if (!frontmatter.matches()) {
            throw invalid(manifest, "missing YAML frontmatter");
        }

        final Object header;
        try {
            header = yaml.load(frontmatter.group(1));
        }
        catch (final YAMLException exception) {
            throw new IllegalArgumentException(manifest + ": invalid YAML frontmatter", exception);
        }
        if (!(header instanceof Map<?, ?> metadata)) {
            throw invalid(manifest, "frontmatter must be a mapping");
        }

        if (!(metadata.get("name") instanceof String name) || name.length() > 64
                || !NAME.matcher(name).matches() || !name.equals(manifest.getParent().getFileName().toString())) {
            throw invalid(manifest, "name must be valid and match the skill directory");
        }
        final Path previous = seen.putIfAbsent(name, manifest);
        if (previous != null) {
            throw invalid(manifest, "duplicate skill name " + name + " (also " + previous + ")");
        }
        if (!(metadata.get("description") instanceof String description)
                || description.isBlank() || description.codePointCount(0, description.length()) > 1024) {
            throw invalid(manifest, "description must contain 1–1024 characters");
        }

        final Path skillDirectory = manifest.getParent().toRealPath();
        final var links = INLINE_LINK.matcher(frontmatter.group(2));
        while (links.find()) {
            final String target = links.group(1);
            final URI uri = URI.create(target);
            final String path = uri.getPath();
            if (uri.isAbsolute() || uri.getAuthority() != null || path == null
                    || path.isEmpty() || path.startsWith("/")) {
                continue;
            }
            final Path linked = skillDirectory.resolve(path);
            if (!Files.exists(linked) || !linked.toRealPath().startsWith(skillDirectory)) {
                throw invalid(manifest, "relative link does not resolve within the skill: " + target);
            }
        }
    }

    private static IllegalArgumentException invalid(Path path, String message) {
        return new IllegalArgumentException(path + ": " + message);
    }
}
