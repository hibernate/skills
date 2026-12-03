---
name: hibernate-ecosystem
description: >
  Choose Hibernate libraries, Maven and Gradle plugins, annotation processors,
  or upgrade recipes for an application. Use when identifying available
  capabilities or finding documentation for the application's Hibernate version.
---

# Hibernate libraries and tooling

## Libraries

| Project | What it enables |
| --- | --- |
| [Hibernate ORM](https://hibernate.org/orm/) | Map Java objects to relational databases with Jakarta Persistence, HQL, and Criteria. ORM modules include Envers for auditing, Spatial for geographic data, and Vector for vector queries. |
| [Hibernate Data Repositories](https://hibernate.org/repositories/) | Generate Jakarta Data repository implementations at compile time with Hibernate Processor. Uses Hibernate ORM. |
| [Hibernate Search](https://hibernate.org/search/) | Index domain objects and query them with Lucene, Elasticsearch, or OpenSearch. Integrates with ORM for automatic indexing and also has a standalone mapper. |
| [Hibernate Validator](https://hibernate.org/validator/) | Validate object, method, and constructor constraints through Jakarta Validation. |
| [Hibernate Reactive](https://hibernate.org/reactive/) | Use ORM mappings with nonblocking SQL clients and Mutiny or CompletionStage APIs. |
| [Hibernate NoSQL](https://hibernate.org/nosql/) | Use ORM mappings with supported NoSQL datastores via connectors and dialects. Check the release page for availability and supported backends. |

## Build and upgrade tooling

| Tool | What it enables |
| --- | --- |
| [ORM build plugins](https://hibernate.org/orm/tooling/) | Maven `org.hibernate.orm:hibernate-maven-plugin` and Gradle plugin ID `org.hibernate.orm` provide optional build-time bytecode enhancement. ORM 7.4 integrated Hibernate Tools reverse engineering into these plugins. The Maven plugin also offers `transformHbm` for converting legacy mapping XML. |
| [Hibernate Tools](https://hibernate.org/tools/documentation/) | Reverse-engineer entities and other artifacts from an existing database schema. For older setups, check the standalone `hibernate-tools-maven` and `hibernate-tools-gradle` documentation. |
| [Hibernate Processor](https://hibernate.org/orm/processor/) | `org.hibernate.orm:hibernate-processor` generates the Jakarta Persistence static metamodel, checks supported queries at compile time, and generates Jakarta Data repositories. Older ORM series may use `hibernate-jpamodelgen`. |
| [Search annotation processor](https://docs.hibernate.org/stable/search/reference/en-US/html_single/#static-metamodel) | `org.hibernate.search:hibernate-search-processor` generates a typed search metamodel from indexed mappings. |
| [Validator annotation processor](https://hibernate.org/validator/tooling/) | `org.hibernate.validator:hibernate-validator-annotation-processor` checks constraint declarations at compile time. |
| [Hibernate migration recipes](https://github.com/hibernate/hibernate-migration-recipes) | `org.hibernate.migration:hibernate-migration-recipes` supplies OpenRewrite recipes for supported upgrades. Run them via OpenRewrite's Maven or Gradle plugin, select the recipe for the target series, and review the generated changes and migration guide. |

## Find version-matched documentation

Check the resolved dependency versions or framework BOM before choosing docs
or adding tooling. Use the project's **Releases** page for compatibility and
artifact coordinates, and **Documentation** or **Migration guides** for the
matching series. Configure processors on the compiler's annotation processor
path in Maven or with `annotationProcessor` in Gradle.

The metadata at `https://hibernate.org/metadata/<slug>.json` covers `orm`,
`search`, `validator`, `reactive`, and `nosql`. Select the application's
major.minor series:

```sh
curl -fsSL https://hibernate.org/metadata/orm.json |
  jq --arg series '7.4' '.series[$series].links'
```

Look for `reference_doc.html_url`, `doc.html_url`, and migration entries.
Resolve relative URLs against `https://hibernate.org` and replace
`{series.version}` placeholders with the selected series. For new
applications, look for `status: latest-stable` and check compatibility across
projects. Use the recipe README and the ORM tooling docs for plugin and
recipe details.
