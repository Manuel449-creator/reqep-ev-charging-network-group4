# Requirements checklist

## FA4 - Collaboration base

| Requirement | Project element |
|---|---|
| Public repository | Manuel449-creator/reqep-ev-charging-network-group4 |
| Team and lecturer access | Existing repository collaborators |
| Kanban board | Project 2: Backlog, Ready, In progress, In review, Done |
| All User Stories | 32 story issues retaining C-xx / O-xx IDs |
| Priorities | Static MVP stories identified for IA6 |
| IntelliJ / Git | Maven project, shared run configurations and Git remote |
| Repository URL | `FA4-submission.txt` |

## FA5 - Domain model

| Requirement | Project element |
|---|---|
| Complete MVP model | One diagram in `domain-model/Domain-Model_Group4.pdf` |
| Attributes, methods and relationships | Domain-level fields and operations, cardinalities and ownership |
| Managers and Main | LocationManager, CustomerManager, Main |
| Glossary consistency | Customer Account, Network Status, Price List, Ledger and remaining domain terms included |
| Editable model | `domain-model/domain-model.mmd` |
| Domain rules and scope | `domain-model/domain-model.md` |
| Original design | Original Modelio export retained in `domain-model/history/` |

## IA6 - Static MVP

| Criterion | Coverage |
|---|---|
| At least two cases per static story | C-01: 5; O-01: 3; O-02: 3; O-05: 5; O-06: 7; O-14: 3 |
| 10 Locations, 2-5 Charging Points each | 33 explicitly identified Charging Points and modes in E-O1 |
| 5 Customers | Identified Customers and Customer Accounts in E-C1 / E-O4 |
| Shared examples | Main and scenarios load `src/main/resources/examples/` |
| Java implementation | Domain objects, management classes, typed errors and step definitions |
| Independent demonstration | Main exercises all six static stories |
| Technical integrity | Six JUnit cases outside the business specifications |
| Reproducible build | Maven Wrapper, JDK 21+ |
| Validation | 26 Cucumber + 6 JUnit cases; commands and results in `validation/TEST-RESULTS.txt` |

## Later scope

IA7 implements pricing, Top-ups, Charging Sessions, Network Status and Ledger functionality. `requirements/future-epics.md` maps the corresponding story IDs. The full MVP domain design includes these concepts; only the static IA6 behavior is claimed as implemented here.
