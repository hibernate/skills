# Hibernate Agent Skills

This repository shares [Agent Skills](https://agentskills.io/) for working on
Hibernate projects and for building applications with Hibernate.

## Status

This repository is experimental and may change substantially.
Project-specific contributor skills, such as the Hibernate ORM skill,
may move to their respective project repositories. Application-developer
skills are not yet available.

## Layout

- `skills/contributors/` contains skills for developing and maintaining
  Hibernate projects.
- `skills/users/` is reserved for skills for application developers.

Each skill has its own directory with a `SKILL.md` and any supporting files
it needs.

## Installation

List the available skills and install the ones relevant to your work.

```sh
npx skills add hibernate/skills --list
npx skills add hibernate/skills --skill hibernate-metadata
```

## Contributing

Place new skills in the directory for their intended audience. In the
`SKILL.md` description, explain what the skill helps an agent do and when to
use it. Keep supporting files with the skill and link to them using relative
paths.
