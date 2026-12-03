# Hibernate Agent Skills

This repository shares [Agent Skills](https://agentskills.io/) for working on
Hibernate projects and for building applications with Hibernate.

## Status

This repository is experimental and may change substantially.
Project-specific contributor skills, such as the Hibernate ORM skill,
may move to their respective project repositories.

## Layout

### Contributing to Hibernate

`skills/contribute/` contains skills for developing and maintaining Hibernate
projects. Contributors can also install the skills under `skills/use/`.

### Using Hibernate in applications

`skills/use/` contains skills for application developers, including
[an overview of Hibernate libraries and tooling](skills/use/hibernate-ecosystem/SKILL.md)
and [guidance on Hibernate project metadata](skills/use/hibernate-metadata/SKILL.md).

Each skill has its own directory with a `SKILL.md` and any supporting files
it needs.

## Installation

List the available skills and install the ones relevant to your work.

```sh
npx skills add hibernate/skills --list
npx skills add hibernate/skills --skill hibernate-metadata
```

## Contributing

Place new skills in the directory that matches the work they support. In the
`SKILL.md` description, explain what the skill helps an agent do and when to
use it. Keep supporting files with the skill and link to them using relative
paths.
