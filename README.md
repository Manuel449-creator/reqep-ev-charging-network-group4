# EV Charging Network - Group 4

Requirements Engineering Project, WS 2026, FH Technikum Wien. A Java business-domain application developed with Gherkin acceptance criteria and Cucumber.

## Run

Requires Java 21 or newer. Set `JAVA_HOME` to the selected JDK. Maven is provided by the Apache Maven Wrapper; the first execution needs an Internet connection to download Maven and dependencies.

```sh
./mvnw clean test
./mvnw compile exec:java
```

On Windows use `mvnw.cmd`. In IntelliJ IDEA, open `pom.xml` as a Maven project, select a Java SDK, and run `RunCucumberTest` or `Main`. Shared run configurations are in `.run/`.

## IA6: static MVP

| Story | Functionality | Acceptance cases |
|---|---|---:|
| C-01 | Register Customers; the system assigns Customer IDs and prepaid Customer Accounts; equal names allowed | 4 |
| O-01 | Create Locations | 3 |
| O-02 | View Locations and installed Charging Points | 3 |
| O-05 | Add AC/DC Charging Points | 5 |
| O-06 | Record Operating Status; a faulty point must be repaired before it can be Occupied | 7 |
| O-14 | View registered Customers and their Customer Accounts | 3 |

The 25 Cucumber cases are grouped by Epic in three feature files and tagged with the original story IDs. Six JUnit tests cover collection integrity and input validation. The Given steps of the feature files specify the example data explicitly: 10 Locations with 2 to 5 Charging Points each (33 in total, every Charging Point ID and Charging Mode listed) and 5 Customers. `Main` demonstrates all six stories with the same data, loaded from `src/main/resources/examples/`, independently of the test code.

No GUI, database, authentication or external charging hardware is required for this course iteration.

## Structure

- `src/main/java/at/technikum/evcharging/model/`: business objects and management classes. Package-scoped constructors enforce creation through the managers and owning aggregates.
- `src/main/java/at/technikum/evcharging/support/`: validation and typed business rejection reasons.
- `src/main/java/at/technikum/evcharging/demo/`: loader for the shared example data.
- `src/main/resources/examples/`: demo data for `Main` (same examples as the feature files).
- `src/test/resources/at/technikum/evcharging/features/`: English Gherkin specifications.
- `src/test/java/at/technikum/evcharging/steps/`: shared scenario vocabulary, isolated per scenario.
- `src/test/java/at/technikum/evcharging/model/`: technical integrity tests.
- `docs/domain-model/`: complete one-page MVP domain model, editable Mermaid source and domain rules.
- `docs/submitted/`: original Glossary, User Story Map and User Stories.
- `docs/validation/TEST-RESULTS.txt`: commands and latest test totals.

## Domain decisions

`Location` is the canonical Glossary term for a charging station. At Registration the system assigns the Customer ID (C001, C002, ...); Customer names may repeat. Registration creates one Customer Account (ACC-C001, ...) with zero prepaid credit. Charging Point IDs are unique within their owning Location. A new Location may be empty during configuration; the example quantities do not limit future growth.

In IA6 the Owner records the physical Operating Status. This is not a Charging Session and does not bill credit. Team assumption (not stated in the Customer Needs): a Charging Point that is Out of Order must return to Available before it can become Occupied. Session-driven state changes, Price Lists, Network Status and Ledger operations belong to IA7. Their complete design remains visible in the [domain model](docs/domain-model/domain-model.md).

## Requirements and collaboration

- Repository: https://github.com/Manuel449-creator/reqep-ev-charging-network-group4
- Kanban board: https://github.com/users/Manuel449-creator/projects/2
- Requirements: [Glossary](docs/glossary.md), [Epics and User Stories](docs/epics-user-stories.md), [scope checklist](docs/anforderungen-checkliste.md).
- Team: Konstantin Mikula, Christopher Schramme, Manuel Wagner.

Every User Story is a GitHub issue on the Kanban board; implemented stories are closed with a reference to the pull request that integrated them. Personal contributions and AI-tool use are reflection topics for the final presentation (see `docs/presentation/development-support.md`).

FA4, FA5 and IA6 are due 9 December 2026. Dynamic MVP functionality follows in IA7; remaining requirements, edge cases and the final presentation follow in FA8-FA10.
