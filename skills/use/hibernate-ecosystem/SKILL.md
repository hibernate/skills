---
name: hibernate-ecosystem
description: >
  Choose Hibernate libraries, Maven and Gradle plugins, annotation processors,
  or upgrade recipes for an application. Use when identifying available
  capabilities or finding documentation for the application's Hibernate version.
---

# Hibernate libraries and tooling

## Using Hibernate in frameworks

Start with the docs for the application's framework or server version.
Its managed dependencies, configuration, and persistence bootstrap may
override the standalone Hibernate setup below. Use Hibernate docs for the
version your framework actually supplies.

| Framework | Where to start |
| --- | --- |
| Spring Boot | Add `org.springframework.boot:spring-boot-starter-data-jpa` and configure the datasource and `spring.jpa.*` properties. [JPA and Spring Data JPA](https://docs.spring.io/spring-boot/reference/data/sql.html#data.sql.jpa-and-spring-data) |
| Quarkus | Add `io.quarkus:quarkus-hibernate-orm` and the JDBC extension for your database. Configure the datasource and ORM in `application.properties`. [Hibernate ORM guide](https://quarkus.io/guides/hibernate-orm) |
| WildFly | Use the server-provided Hibernate ORM and configure a persistence unit with a WildFly datasource. [Hibernate quickstart](https://docs.wildfly.org/quickstart/hibernate/README.html) |
| Open Liberty | Configure Hibernate as a third-party Jakarta Persistence provider and select the persistence container feature for your Liberty version. [Hibernate persistence unit example](https://www.openliberty.io/docs/latest/data-store-configuration.html) |

## Libraries

Add library coordinates under Maven `<dependencies>` or Gradle
`implementation`. Use a compatible version from the application's BOM when
available. The setup links point to stable docs where available.

| Project | What it enables | How to add it |
| --- | --- | --- |
| Hibernate ORM | Relational persistence with Jakarta Persistence, HQL, and Criteria. ORM modules include Envers for auditing, Spatial for geographic data, and Vector for vector queries. | Add `org.hibernate.orm:hibernate-core` and the JDBC driver for your database. Use `org.hibernate.orm:hibernate-platform` to align ORM modules such as `hibernate-envers`, `hibernate-spatial`, and `hibernate-vector`. [ORM quickstart](https://docs.hibernate.org/stable/orm/quickstart/html_single/) |
| Hibernate Data Repositories | Generate Jakarta Data repository implementations at compile time. | Add `jakarta.data:jakarta.data-api` and Hibernate ORM, then configure Hibernate Processor. [Project setup](https://docs.hibernate.org/stable/orm/repositories/html_single/) |
| Hibernate Search | Index domain objects and query them with Lucene, Elasticsearch, or OpenSearch. | Under `org.hibernate.search`, add `hibernate-search-mapper-orm` or `hibernate-search-mapper-pojo-standalone` plus either `hibernate-search-backend-lucene` or `hibernate-search-backend-elasticsearch` (also for OpenSearch). Use `hibernate-search-bom` to align versions. [ORM setup](https://docs.hibernate.org/stable/search/getting-started/orm/en-US/html_single/) · [Standalone setup](https://docs.hibernate.org/stable/search/getting-started/standalone/en-US/html_single/) |
| Hibernate Validator | Validate object, method, and constructor constraints through Jakarta Validation. | Add `org.hibernate.validator:hibernate-validator` and, for standalone use with the default message interpolator, a Jakarta EL implementation such as `org.glassfish.expressly:expressly`. [Getting started](https://docs.hibernate.org/stable/validator/reference/en-US/html_single/#validator-gettingstarted) |
| Hibernate Reactive | Use ORM mappings with nonblocking SQL clients and Mutiny or CompletionStage APIs. | Add `org.hibernate.reactive:hibernate-reactive-core` and the Vert.x client for your database. Check compatibility before choosing the Reactive series. [Project setup](https://docs.hibernate.org/stable/reactive/reference/html_single/) · [Release compatibility](https://hibernate.org/reactive/releases/) |
| Hibernate NoSQL | Use ORM mappings with supported NoSQL datastores. | For Milvus or Neo4j, import `org.hibernate.nosql:hibernate-platform` and add `hibernate-nosql-core` plus the backend module from the same group. For MongoDB, see the separately published MongoDB extension. [NoSQL 1.0 development guide](https://docs.hibernate.org/nosql/1.0/userguide/html_single/) · [Supported datastores](https://hibernate.org/nosql/) |

## Build and upgrade tooling

For annotation processors, use `maven-compiler-plugin` with
`annotationProcessorPaths` or Gradle's `annotationProcessor` configuration.
Match the processor version to the corresponding Hibernate library.

| Tool | What it enables | How to add it |
| --- | --- | --- |
| ORM build plugins | Optional build-time bytecode enhancement. Starting with ORM 7.4, they also reverse-engineer entities from an existing schema. The Maven plugin offers `transformHbm` for legacy mapping XML. | Declare `org.hibernate.orm:hibernate-maven-plugin` under Maven `<build><plugins>` or apply Gradle plugin ID `org.hibernate.orm`, then configure the relevant goal or task. [Maven and Gradle setup](https://hibernate.org/orm/tooling/#tooling-for-hibernate-orm) |
| Hibernate Processor | Generate the Jakarta Persistence static metamodel and Jakarta Data repositories, and check supported queries at compile time. | Add `org.hibernate.orm:hibernate-processor` to the processor path. Older ORM series may use `hibernate-jpamodelgen`. [Processor setup](https://docs.hibernate.org/stable/orm/repositories/html_single/) |
| Search annotation processor | Generate a typed search metamodel from indexed mappings. | Add `org.hibernate.search:hibernate-search-processor` and the same Search backend used by the application to the processor path. [Enabling the processor](https://docs.hibernate.org/stable/search/reference/en-US/html_single/#static-metamodel) |
| Validator annotation processor | Check constraint declarations at compile time. | Add `org.hibernate.validator:hibernate-validator-annotation-processor` to the processor path. [Maven and Gradle setup](https://docs.hibernate.org/stable/validator/reference/en-US/html_single/#validator-annotation-processor) |
| Hibernate migration recipes | Automate supported upgrade edits with OpenRewrite. | Add `org.hibernate.migration:hibernate-migration-recipes` as an OpenRewrite Maven plugin dependency or a Gradle `rewrite` dependency. Activate the recipe for the target series and preview with `rewrite:dryRun` or `rewriteDryRun`. [Available recipes](https://github.com/hibernate/hibernate-migration-recipes#available-migrations) · [Maven](https://docs.openrewrite.org/reference/rewrite-maven-plugin) · [Gradle](https://docs.openrewrite.org/reference/gradle-plugin-configuration) |

The standalone Hibernate Tools plugins moved into Hibernate ORM in 7.4.
For updated coordinates and migration steps, see
[Hibernate Tools Moves to Hibernate ORM](https://in.relation.to/2026/05/04/hibernate-tools-moves-to-orm/).

## Find version-matched documentation

Check the resolved dependency versions or framework BOM before choosing docs
or adding tooling. Use the project's **Releases** page for compatibility and
artifact coordinates, and **Documentation** or **Migration guides** for the
matching series.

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
projects.
