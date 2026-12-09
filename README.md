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
| C-01 | Register Customers and identified Customer Accounts; allow equal names | 5 |
| O-01 | Create Locations | 3 |
| O-02 | View Locations and installed Charging Points | 3 |
| O-05 | Add AC/DC Charging Points | 5 |
| O-06 | Record Operating Status and reject invalid fault-to-occupancy changes | 7 |
| O-14 | View registered Customers and Customer Account identifiers | 3 |

The 26 Cucumber cases are grouped by Epic in three feature files and tagged with the original story IDs. Six JUnit tests cover collection integrity and input validation. The feature data explicitly specifies 10 Locations with 2 to 5 Charging Points each (33 total), including every Charging Point ID, Charging Mode and initial Operating Status. Five example Customers have individual Customer Accounts. `Main` and the test suite load the same example-data files.

No GUI, database, authentication or external charging hardware is required for this course iteration.

## Structure

- `src/main/java/at/technikum/evcharging/model/`: business objects and management classes. Package-scoped constructors enforce creation through the managers and owning aggregates.
- `src/main/java/at/technikum/evcharging/support/`: validation and typed business rejection reasons.
- `src/main/java/at/technikum/evcharging/demo/`: loader for the shared example data.
- `src/main/resources/examples/`: explicit shared network and Customer data.
- `src/test/resources/at/technikum/evcharging/features/`: English Gherkin specifications.
- `src/test/java/at/technikum/evcharging/steps/`: shared scenario vocabulary, isolated per scenario.
- `src/test/java/at/technikum/evcharging/model/`: technical integrity tests.
- `docs/domain-model/`: complete one-page MVP domain model, editable Mermaid source and domain rules.
- `docs/submitted/`: original Glossary, User Story Map and User Stories.
- `docs/validation/TEST-RESULTS.txt`: reproducible commands and latest test totals.

## Domain decisions

`Location` is the canonical Glossary term for a charging station. Customer ID is unique; Customer names may repeat. Registration creates one Customer Account with its own ID and zero prepaid credit. Charging Point IDs are unique within their owning Location. A new Location may be empty during configuration; the example quantities do not limit future growth.

In IA6 the Owner records the physical Operating Status. This is not a Charging Session and does not bill credit. Out of Order must return to Available before it can become Occupied. Session-driven state changes, Price Lists, Network Status and Ledger operations belong to IA7. Their complete design remains visible in the [domain model](docs/domain-model/domain-model.md).

## Requirements and collaboration

- Repository: https://github.com/Manuel449-creator/reqep-ev-charging-network-group4
- Kanban board: https://github.com/users/Manuel449-creator/projects/2
- Requirements: [Glossary](docs/glossary.md), [Epics and User Stories](docs/epics-user-stories.md), [scope checklist](docs/anforderungen-checkliste.md).
- Team: Konstantin Mikula, Christopher Schramme, Manuel Wagner.

GitHub issues identify the work items. Their state records integration of the corresponding implementation. Commit authorship reflects the actual repository history; the project does not require each member to have a separate commit. Personal contribution and AI-tool use are reflection topics for the final presentation.

FA4, FA5 and IA6 are due 9 December 2026. Dynamic MVP functionality follows in IA7; remaining requirements, edge cases and the final presentation follow in FA8-FA10.
