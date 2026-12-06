# EV Charging Network - REQEP Group 4

IA6 static MVP, prepared for review on 6 December 2026. **Nothing has been submitted to Moodle.**

Course: Requirements Engineering Project, WS 2026, FH Technikum Wien. Team: Konstantin Mikula, Christopher Schramme, Manuel Wagner.

## Run in IntelliJ IDEA

Open this directory or `pom.xml` as a Maven project. Select a Java SDK 21 or newer. The existing project uses Oracle OpenJDK 27. Install/enable the Cucumber for Java, Gherkin and Mermaid plugins as needed.

- **All Cucumber tests**: shared run configuration in `.run/`, or run `RunCucumberTest`.
- **Main**: shared run configuration in `.run/`, or run `at.technikum.evcharging.Main`.
- **Domain Model**: open `docs/domain-model/domain-model.md` in the Markdown preview or either `.mmd` source in the Mermaid editor.

With Maven on the command line:

```sh
mvn clean test
mvn compile exec:java
```

The first run downloads the Maven dependencies if they are not cached. Surefire writes test results to `target/surefire-reports/`. There is no GUI, database, authentication or external charging hardware.

## Implemented IA6 scope

| Story | Epic / feature file | Behaviour |
|---|---|---|
| C-01 | E-C1 / ec1_get_started.feature | Register Customers with new prepaid Customer Accounts |
| O-01 | E-O1 / eo1_manage_network.feature | Create a Location |
| O-02 | E-O1 / eo1_manage_network.feature | View all Locations |
| O-05 | E-O1 / eo1_manage_network.feature | Add AC/DC Charging Points to a Location |
| O-06 | E-O1 / eo1_manage_network.feature | Update the Operating Status of a Charging Point |
| O-14 | E-O4 / eo4_manage_customers.feature | View registered Customers |

25 executable Cucumber cases pass, including Scenario Outline examples. Every static User Story has at least two cases. The feature data contains **10 Locations, 2 to 5 Charging Points per Location (33 total), and 5 Customers**. Main creates the same example network, shows every static story and demonstrates the duplicate safeguard independently of test code.

Glossary, story IDs and Epic structure follow the submissions from 25 November. The canonical term for a charging station is **Location**. All eight Epic feature files remain in place; five describe later work and intentionally have no IA6 scenarios.

## Design and assumptions

The business classes are `Location`, `ChargingPoint`, `Customer`, `ChargingMode`, `OperatingStatus`, with `LocationManager`, `CustomerManager` and `Main`. `Names` is a small validation utility. The new Customer Account starts at EUR 0.00. Top-ups, pricing, Charging Sessions, Network Status and Ledger functionality are planned for IA7, in line with the existing iteration split.

Names and Charging Point IDs are trimmed and compared case-insensitively. Customer names are unique in this name-based in-memory MVP. Charging Point IDs are unique only within their Location. A new Location may be empty while it is being configured; the sample counts do not impose an upper limit on future growth. The Owner can explicitly set any of the three defined Operating Status values. Collection membership is returned as read-only insertion-ordered snapshots.

See `docs/domain-model/domain-model.md` and the two-page PDF for the implemented model and the clearly marked IA7 design proposal. The original Modelio PDF is preserved for the final presentation's design reflection.

## Validation

Verified locally with Oracle OpenJDK 27.0.1.1, Maven, Cucumber 8.1.0, JUnit 6.1.3, Java release target 21. Acceptance cases were written first: 25 undefined cases in the initial run, then 25 passing cases after implementation. No scenarios are skipped and an empty suite is an error.

See `docs/validation/` for the before/after logs, Surefire report and Main output. The logs show the local test-first cycle; they do not represent earlier team development history. This revision was prepared with AI assistance and is awaiting the user's and team's review.

## Collaboration and deliverables

- Public repository: https://github.com/Manuel449-creator/reqep-ev-charging-network-group4
- Kanban board: https://github.com/users/Manuel449-creator/projects/2
- GitHub access verified on 6 December: `RobertJonasFH`, `wi25b019`, `wi25b065` are collaborators.
- The board contains all 32 story issues and prioritizes the six static stories in Ready. This revision is published on the `codex/ia6-static-mvp-review` branch for review. The board remains as observed before integration.
- The original IntelliJ project already has a Git mapping and the repository remote configured. This source archive can be opened directly as a separate review copy.
- **FA4**: repository URL prepared in `docs/FA4-submission.txt`.
- **FA5**: `docs/domain-model/Domain-Model_Group4.pdf` plus editable Mermaid sources.
- **IA6**: `Project-MVP1_Group4.zip`.

FA4, FA5 and IA6 are due **9 December 2026, 23:59 Europe/Vienna**. IA7 is due 11 January 2027; FA8-FA10 are due 25 January 2027. Later deliverables are not implemented in this IA6 review copy.

## Team workflow

Backlog -> Ready -> In progress -> In review -> Done. Pick a story, create a feature branch, define acceptance criteria, implement the business logic and steps, extend Main, and request a teammate's review. Do not mark the online stories Done until the team has reviewed and integrated this copy.
