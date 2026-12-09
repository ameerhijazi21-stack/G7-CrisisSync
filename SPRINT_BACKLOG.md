# SPRINT_BACKLOG – Group 7 (CrisisSync)

Course 61756 – Engineering Methods for Software Systems Development, ORT Braude College, 2026–2027.

## Team

| Full name | ID | College email | Area of responsibility |
|---|---|---|---|
| Ameer Hijazi | 213910532 | ameer.hijazi@e.braude.ac.il | Sequence diagrams; OCSF broadcast (live sync); SCRUM documentation |
| Ayham Awad | 213040876 | Aiham.Awad@e.braude.ac.il | Activity diagrams; Race Condition prevention (optimistic locking); server event log |
| Oudai Jumaa | 206977902 | Oudai.Jumaa@e.braude.ac.il | Class diagram (ECB, Design Pattern); ARCHITECTURE.md; unified VP model; JAR build |
| Mohamed Diab | 325555217 | Mohamed.diab2@e.braude.ac.il | Package diagram; JavaFX client screens (connect, equipment table); server monitor |

**Product Owner:** Mohamed Diab – owns the Product Backlog and priorities, accepts finished items against the requirements.
**Scrum Master:** Ameer Hijazi – runs the sprints, keeps this file and the repository up to date, removes blockers.

## Product Backlog (up to Assignment 3)

| ID | Item | Priority | Target |
|---|---|---|---|
| PB-01 | UML model: Activity, Class (ECB), Sequence, Package diagrams | High | Assignment 2 |
| PB-02 | Distributed prototype: 1 server + 3 clients over OCSF, MySQL `crisissync_proto` | High | Assignment 2 |
| PB-03 | Live equipment table with broadcast to all clients | High | Assignment 2 |
| PB-04 | Race Condition prevention on equipment reservation | High | Assignment 2 |
| PB-05 | Server monitor: connected clients and event log | Medium | Assignment 2 |
| PB-06 | Login and user roles (administrator, logistics officer, dispatcher, field commander, field crew) | High | Assignment 3 |
| PB-07 | Event management and task dependency DAG (Blocked / Ready / Active / Completed / Cancelled) | High | Assignment 3 |
| PB-08 | All-or-nothing resource package reservation and automatic allocation | High | Assignment 3 |
| PB-09 | Task completion report and resource release | High | Assignment 3 |
| PB-10 | Monthly SLA and utilization reports | Medium | Assignment 3 |
| PB-11 | Billing adapter to the external clearing system (mock) | Medium | Assignment 3 |
| PB-12 | Audit log of system actions | Medium | Assignment 3 |

## Sprints

Hours are filled in by each member for his own tasks.

### Sprint 1 – 20.11 to 26.11
**Goal:** Plan Assignment 2 and agree on the ECB architecture.

| Task | Owner | Hours | Status |
|---|---|---|---|
| Read the assignment, split the work | All | TODO | Done |
| Activity diagram 1 – resource package reservation | Ayham | TODO | Carried over |
| Activity diagram 2 – SLA report | Ayham | TODO | Carried over |
| Package diagram (layered ECB) | Mohamed | 2 | Carried over |

### Sprint 2 – 27.11 to 03.12
**Goal:** Class and Sequence diagrams.

| Task | Owner | Hours | Status |
|---|---|---|---|
| SD1 – reserve resource package incl. Race Condition | Ameer | 6 | Done |
| SD2 – generate and view SLA reports | Ameer | 4 | Done |
| Class list required by the sequence diagrams (contract) | Ameer | 2 | Done |
| Package diagram (layered ECB) | Mohamed | 4 | Done |
| Class diagram (ECB) + Design Pattern | Oudai | TODO | Done |
| Activity diagrams 1–2 | Ayham | TODO | Carried over |

### Sprint 3 – 04.12 to 10.12
**Goal:** Prototype skeleton, MySQL, OCSF server, Race Condition prevention.

| Task | Owner | Hours | Status |
|---|---|---|---|
| Shared prototype skeleton, SQL script, task split | Ameer | 5 | Done |
| Live sync – BroadcastController, status update panel | Ameer | 4 | Done |
| Sequence diagrams: controller routing, error and rejected branches | Ameer | 2 | Done |
| Class diagram: remove duplicates, layout, rename SettlementSystem to BillingAdapter | Ameer | 1 | Done |
| Unified `G7_Assignment2.vpp` with all 6 diagrams (merge PRs #11, #12) | Ameer | 1 | Done |
| Align Class diagram with sequence diagrams | Oudai | TODO | In progress |
| Activity diagrams 1–2 (PlantUML, PNG and VP file) | Ayham | TODO | Done |
| Optimistic locking, event log | Ayham | TODO | In progress |
| Connect screen, equipment table, server monitor | Mohamed | 8 | Done |
| Package diagram: client.boundary imports common.entity | Mohamed | 1 | Done |

### Sprint 4 – 11.12 to 17.12
**Goal:** Integration, test on 4 computers, submission and defense.

| Task | Owner | Hours | Status |
|---|---|---|---|
| ARCHITECTURE.md in the repository root | Oudai | TODO | To do |
| Merge branches, build both JARs | All | TODO | To do |
| Test the defense scenario on 4 computers | All | TODO | To do |
| Submit `G7_Assignment2.zip` on Moodle | Ameer | TODO | To do |
