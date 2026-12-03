# Contributing to Hibernate Agent Skills

Start with the [shared Hibernate contribution guidelines](https://github.com/hibernate/.github/blob/main/CONTRIBUTING.md)
for general contribution and pull request conventions.

## What belongs here

- Use `skills/contribute/` for workflows that help contributors across
  Hibernate repositories.
- Use `skills/use/` to help agents find relevant Hibernate projects, tools,
  and version-matched documentation. For example, an agent working with
  Hibernate ORM and Elasticsearch should know to look at Hibernate Search.
  An agent helping with an upgrade should check whether Hibernate publishes
  OpenRewrite recipes for the target version.
- Add concise operational hints when they teach an agent something it would
  otherwise miss and change what it does on a concrete task.

Use the relevant project's documentation for general explanations and API
guidance. Link to it from a skill when that helps an agent find the right
section or release series. Keep repository-specific development guidance in
the project it applies to, typically in its `AGENTS.md`. The existing
`hibernate-orm` skill is a candidate for moving into Hibernate ORM's
`AGENTS.md` in a follow-up.

## Writing and checking skills

Use a `SKILL.md` with a name matching its directory and a description that
says when an agent should load it. Keep supporting files with the skill and
link to them using relative paths.

Run these checks from the repository root before submitting a pull request.

```sh
jbang tests/ValidateSkills.java
bash tests/test-installation.sh
```
