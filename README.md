# Hibernate Agent Skills

This repository shares [Agent Skills](https://agentskills.io/) for working on
Hibernate projects and for building applications with Hibernate.

## Status

This repository is experimental and may change substantially.

## Layout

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

See the [contribution guide](CONTRIBUTING.md) for what belongs in this
repository and how to write and validate skills.
