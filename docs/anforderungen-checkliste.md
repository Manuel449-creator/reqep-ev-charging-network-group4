# Requirements checklist - review copy, 6 December 2026

## FA4 - GitHub Project Collaboration Base

| Requirement | Evidence / status |
|---|---|
| Public repository | Existing repository verified in Chrome |
| Invite team and lecturer | RobertJonasFH, wi25b019, wi25b065 are collaborators |
| Kanban project | Existing Project 2 with Backlog, Ready, In progress, In review, Done |
| All User Stories | 32 story issues from Group 4 FA3; original IDs preserved |
| Prioritize stories | Six IA6 stories are in Ready |
| Link IntelliJ | Original local project has Git origin and `.idea/vcs.xml`; board issue 34 is Done |
| Moodle text | `FA4-submission.txt` prepared; not submitted |

## FA5 - Domain Model Diagram

| Requirement | Evidence / status |
|---|---|
| Attributes, methods, cardinalities | Updated Mermaid UML class diagrams |
| Managers and Main | Included on page 1 |
| Composition, aggregation, association, generalization | Across the implemented model and planned IA7 extension |
| Editable source and PDF | `docs/domain-model/` |
| Terminology | Group 4 Glossary; Location = charging station |
| Tool | Mermaid instead of Modelio, as requested by user |
| Moodle | Not submitted |

## IA6 - BDD static MVP

| Story | Executed cases | Result |
|---|---:|---|
| C-01 Registration | 4 | Pass |
| O-01 Create Location | 3 | Pass |
| O-02 View Locations | 3 | Pass |
| O-05 Add Charging Point | 5 | Pass |
| O-06 Update Operating Status | 7 | Pass |
| O-14 View Customers | 3 | Pass |
| Total | 25 | 0 failures, 0 errors, 0 skipped |

- Feature files grouped by the original Epics, with story tags.
- Ten named Locations, 2 to 5 Charging Points each, both AC/DC, 33 Charging Points total.
- Five fictional example Customers with new prepaid Customer Accounts.
- Java step definitions call the domain and management classes and assert outcomes.
- Main independently demonstrates all six static stories.
- Test-first cycle captured in `docs/validation/`: undefined -> implemented and passing.
- Suite fails if no tests are found.
- Maven/IntelliJ project archive prepared; not submitted.

## Later iterations

IA7: dynamic MVP (C-04, C-05, C-08, C-10, C-12, C-13, C-15, O-08, O-12, O-16) remains open. FA8-FA10 (final story map, complete release, presentation) remain open. The five future Epic files contain no executable scenarios yet. The dynamic classes in the FA5 model are a design proposal and are not claimed as implemented.

The current copy is published on the `codex/ia6-static-mvp-review` branch and is awaiting review. Nothing has been uploaded to or submitted in Moodle.
