"""Check skill frontmatter and inline links to bundled files."""

import re
from pathlib import Path
from urllib.parse import unquote, urlsplit

import yaml


SKILLS = Path(__file__).resolve().parents[1] / "skills"
NAME = re.compile(r"[a-z0-9]+(?:-[a-z0-9]+)*")
INLINE_LINK = re.compile(r"\]\(([^\s)]+)\)")


def validate_skills():
    manifests = sorted(SKILLS.rglob("SKILL.md"))
    if not manifests:
        raise ValueError(f"{SKILLS}: no skills found")

    seen = {}
    for manifest in manifests:
        opening, separator, remainder = manifest.read_text(encoding="utf-8").partition("\n")
        header, closing, body = remainder.partition("\n---\n")
        if opening != "---" or not separator or not closing:
            raise ValueError(f"{manifest}: missing YAML frontmatter")

        metadata = yaml.safe_load(header)
        if not isinstance(metadata, dict):
            raise ValueError(f"{manifest}: frontmatter must be a mapping")
        name = metadata.get("name")
        if (
            not isinstance(name, str)
            or len(name) > 64
            or not NAME.fullmatch(name)
            or name != manifest.parent.name
        ):
            raise ValueError(f"{manifest}: name must be valid and match the skill directory")
        if name in seen:
            raise ValueError(f"{manifest}: duplicate skill name {name!r} (also {seen[name]})")
        seen[name] = manifest

        description = metadata.get("description")
        if not isinstance(description, str) or not description.strip() or len(description) > 1024:
            raise ValueError(f"{manifest}: description must contain 1–1024 characters")

        for target in INLINE_LINK.findall(body):
            url = urlsplit(target)
            if url.scheme or url.netloc or not url.path or url.path.startswith("/"):
                continue
            linked_path = (manifest.parent / unquote(url.path)).resolve()
            if not linked_path.is_relative_to(manifest.parent.resolve()) or not linked_path.exists():
                raise ValueError(f"{manifest}: relative link does not resolve within the skill: {target}")

    print(f"Validated {len(manifests)} skills")


if __name__ == "__main__":
    validate_skills()
