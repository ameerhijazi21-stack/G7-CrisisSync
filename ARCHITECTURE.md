# ARCHITECTURE – Group 7 (CrisisSync)

Course 61756 – Engineering Methods for Software Systems Development, ORT Braude College, 2026–2027.
Assignment 2: UML model (ECB), distributed prototype and SCRUM.

## 1. Group details

| Full name | ID | College email | GitHub | Area of responsibility |
|---|---|---|---|---|
| Ameer Hijazi | 213910532 | ameer.hijazi@e.braude.ac.il | ameerhijazi21-stack | Sequence diagrams; OCSF broadcast (live sync); SCRUM documentation |
| Ayham Awad | 213040876 | Aiham.Awad@e.braude.ac.il | Aihamx28 | Activity diagrams; Race Condition prevention (optimistic locking); server event log |
| Oudai Jumaa | 206977902 | Oudai.Jumaa@e.braude.ac.il | OudaiJumaa212 | Class diagram (ECB, Design Pattern); ARCHITECTURE.md; unified VP model; JAR build |
| Mohamed Diab | 325555217 | Mohamed.diab2@e.braude.ac.il | mohameddiab2 | Package diagram; JavaFX client screens (connect, equipment table); server monitor |

**Product Owner:** Mohamed Diab. **Scrum Master:** Ameer Hijazi. Sprints, tasks and hours: [`SPRINT_BACKLOG.md`](SPRINT_BACKLOG.md).

### Responsibility by artifact

| Artifact | Owner | Location |
|---|---|---|
| Activity diagrams AD1, AD2 | Ayham | `Assignment2/diagrams/activity/` |
| Class diagram (ECB) + Design Pattern | Oudai | `Assignment2/diagrams/class/` |
| Sequence diagrams SD1, SD2 | Ameer | `Assignment2/diagrams/sequence/` |
| Package diagram | Mohamed | `Assignment2/diagrams/package/` |
| Unified model (all 6 diagrams) | Oudai, Ameer | `Assignment2/G7_Assignment2.vpp` |
| Client: connect screen, equipment table | Mohamed | `client.boundary`, `client.control` |
| Client: status update panel, live sync (broadcast) | Ameer | `StatusUpdatePanel`, `StatusUpdateClientController`, `BroadcastController` |
| Server: read side, connection tracking, server monitor | Mohamed | `EquipmentQueryController`, `EquipmentDAO`, `ConnectionTracker`, `ServerMonitorScreen` |
| Server: write side, Race Condition prevention, event log | Ayham | `EquipmentUpdateController`, `EquipmentUpdateDAO`, `EventLog`, `EventLogPanel` |
| Shared skeleton, protocol, SQL script | Ameer | `common.protocol`, `CrisisSyncServer`, `db/crisissync_proto.sql` |
| ARCHITECTURE.md, JAR build | Oudai | this file, `Assignment2/prototype/pom.xml` |

## 2. System overview

CrisisSync is an emergency-management system: events, task dependency trees (DAG), all-or-nothing resource package reservation, live status by server push, a billing adapter to an external clearing system, and monthly SLA reports.

| Layer | Technology |
|---|---|
| Client | Java, JavaFX desktop screens |
| Communication | OCSF over TCP/IP (LAN), one `Message` object type in both directions |
| Server | Java, OCSF `AbstractServer`, controllers per use case |
| Data | MySQL, accessed only by the server through DAO classes (JDBC) |
| Modeling | Visual Paradigm 18.1, PlantUML sources next to every diagram |

The model follows **ECB** (Entity – Control – Boundary): boundary classes (screens) talk only to control classes; control classes hold the business logic and use entities and DAOs; entities hold the data and are shared by client and server.

## 3. UML model

All diagrams are in one model file, `Assignment2/G7_Assignment2.vpp`. Each diagram also has a PlantUML source (`.puml`) and a PNG export in `Assignment2/diagrams/`.

### 3.1 Activity diagram 1 – Reserve resource package

Availability check, locking, the all-or-nothing reservation, task completion report and resource release. Swimlanes separate the actors from the controllers.

![AD1 – Reserve resource package](Assignment2/diagrams/activity/AD1_ReserveResources.png)

### 3.2 Activity diagram 2 – Generate and view SLA report

Monthly automatic generation and on-demand generation for a past month, including the "no qualifying events" and retry branches.

![AD2 – SLA report](Assignment2/diagrams/activity/AD2_SlaReport.png)

### 3.3 Class diagram (ECB)

Boundary, control and entity classes with their stereotypes, the OCSF classes (`AbstractServer`, `AbstractClient`) with inheritance, the JavaFX layer and the DAO/JDBC layer. Status and role values are enums. The Design Pattern is marked with a note on the diagram (see section 4).

![Class diagram](Assignment2/diagrams/class/G7_ClassDiagram.png)

### 3.4 Sequence diagram 1 – Reserve resource package (incl. Race Condition)

`alt` fragments for: successful reservation with `sendToAllClients`; Race Condition (one dispatcher wins, the other gets a conflict and a rollback); task cancellation; completion report and resource release. Every lifeline is a class from the Class diagram and every message is one of its methods.

![SD1 – Reserve resource package](Assignment2/diagrams/sequence/SD1_ReserveResourcePackage.png)

### 3.5 Sequence diagram 2 – Generate and view SLA reports

Viewing reports of different months (loop), with the branches: user is not a System Administrator, month is current or future, report already stored, and on-demand generation for a past month.

![SD2 – SLA reports](Assignment2/diagrams/sequence/SD2_GenerateViewSlaReport.png)

### 3.6 Package diagram

![Package diagram](Assignment2/diagrams/package/G7_PackageDiagram.png)

The system is split into three top-level packages that follow the ECB layers, plus the infrastructure libraries.

| Package | Layer | Contents | Depends on |
|---|---|---|---|
| `client.boundary` | UI (JavaFX screens) | `ReservationScreen`, `TaskCompletionScreen`, `ReportScreen` | `client.control`, `common.entity`, `javafx` |
| `client.control` | Client control + OCSF client | `CrisisSyncClient` (extends `AbstractClient`), `ReservationClientController`, `ReportClientController`, `ReservationView`, `ReportView` | `common.protocol`, `common.entity`, `ocsf.client` |
| `common.protocol` | Shared messages | `Message`, `ReservationResult`, `ReportResult`, enums `MessageType`, `ResultStatus` | `common.entity` |
| `common.entity` | Shared domain model | `Task`, `Resource`, `Event`, `AssignmentRecord`, `SlaReport`, enums `TaskState`, `ResourceStatus`, `UserRole`, `EventType` | – |
| `server.boundary` | Server monitor UI | `ServerMonitorScreen` (connected clients, concurrency and audit log) | `server.control`, `javafx` |
| `server.control` | Server control + OCSF server | `CrisisSyncServer` (extends `AbstractServer`), `ReservationController`, `ReportController`, `SlaReportGenerator`, `ReportGenerator`, `ServerEventListener` | `server.dao`, `common.protocol`, `common.entity`, `ocsf.server` |
| `server.dao` | Data access (JDBC) | `TaskDAO`, `ResourceDAO`, `EventDAO`, `ReportDAO` | `common.entity`, `jdbc` («access») |

**Layering rules**

1. **Downward dependencies only.** Every dependency goes from a higher layer to a lower one: boundary → control → dao / common → libraries. The dependency graph has no cycles.
2. **ECB separation.** Boundary packages call only their control package. They import `common.entity` only to display the objects the controllers pass to them (for example, a screen receives a `Task` to show it). They never depend on `server.dao` or `jdbc`.
3. **Exclusive database access.** Only `server.dao` uses JDBC, through a private «access» dependency. Clients reach MySQL only through OCSF messages to the server.
4. **Shared common layer.** `common.entity` and `common.protocol` do not depend on any client or server package, so both JARs include them.
5. **No upward calls (Observer).** Controllers notify screens through view interfaces that the screens implement, so a live OCSF broadcast reaches the JavaFX screens without `control` importing `boundary`.

**«import» vs «access»:** «import» is a public import – the imported names are part of the importing package's interface (for example, a client controller handles `Task` objects from `common.entity`). «access» is a private import – `server.dao` uses JDBC only internally and hides it behind its DAO methods.

## 4. Design Pattern – Strategy

**Where:** in the Class diagram, `AllocationController` holds a reference to the interface `AllocationStrategy` (association "uses"). `NearestAvailableStrategy` implements it. A second use of the same idea is `ReportController` → `ReportGenerator`, implemented by `SlaReportGenerator`.

```
AllocationController ──uses──> «interface» AllocationStrategy
                                    + findBestResources(resources : List)
                                          ▲
                                          ┆ (realization)
                               NearestAvailableStrategy
```

**Which requirement:** automatic resource allocation, **FR-06** (Assignment 1, `REQUIREMENTS.md`, UC13): *"The system shall select resources for automatic allocation by a pluggable selection criterion, where the default criterion is the nearest available resource."*

**Why Strategy:** the selection criterion must be replaceable ("pluggable"). The controller runs the allocation flow (choose resources → reserve the package → retry on conflict, FR-07) and asks the strategy only *which* resources to take. A new criterion (for example lowest engine hours, or a specific station first) is a new class that implements `AllocationStrategy`; `AllocationController` does not change (Open/Closed principle).

**Observer in the prototype:** controllers never call screens directly. Screens implement `EquipmentView`, `StatusUpdateView` and `ServerEventListener`; controllers and `ServerEvents` call these interfaces. This is what lets an OCSF message that arrives on a network thread update a JavaFX screen without the control layer depending on the boundary layer.

## 5. Race Condition prevention – optimistic locking

### The problem

Several clients see the same equipment row in their tables and change it at the same moment (in the defense: three clients try to reserve equipment 101 together). OCSF runs every client connection on its own thread, so the server handles the three requests in parallel. Without protection, all three would "succeed" and the last write would silently overwrite the others.

### The mechanism

Table `Equipment` has a `version` column. Every client keeps the version it saw, and sends it with the update (`StatusUpdateRequest.expectedVersion`). The server runs one SQL statement (`EquipmentUpdateDAO.updateStatusOptimistic`), as defined in the assignment:

```sql
UPDATE Equipment
SET status = ?, current_station_id = ?, version = version + 1, last_status_update = NOW()
WHERE equipment_id = ? AND status = 'Available' AND version = ?
```

- The check (`status = 'Available' AND version = ?`) and the change (`version = version + 1`) are in **the same statement**. MySQL (InnoDB) locks the row while the statement runs, so two updates on the same row are executed one after the other, never interleaved.
- The first request finds the item Available with the expected version → **1 row changed** → the client wins.
- The next requests carry the same (now old) version, and the item is no longer Available → **0 rows changed** → conflict. Nothing is written, so there is nothing to roll back.
- No Java locks (`synchronized`) are needed and the controller keeps no shared state: correctness comes from the database, so it also holds if there were several server instances.

Because of the `status = 'Available'` condition, a client can change only equipment that is Available (for example reserve it, or mark it OutOfService). An item that is Reserved or OutOfService is reset to Available directly in MySQL Workbench.

### The flow on the server

`EquipmentUpdateController.updateStatus`:

| Rows changed | Result to the client | Event log | Other clients |
|---|---|---|---|
| 1 | `UPDATE_SUCCESS` with the fresh row (new version) | `WON` | `EQUIPMENT_UPDATED` broadcast to all clients (`BroadcastController` → `sendToAllClients`) |
| 0 | `UPDATE_CONFLICT` with the current row | `BLOCKED` (version changed, or status not Available) | nothing is sent |

The losing client shows an Alert and its table already holds the winner's row (from the broadcast), so the user can try again on the current version.

### Verification

- `src/test/java/server/RaceConditionCheck.java`: three threads wait on a `CountDownLatch` and update equipment 101 with the same expected version. It prints `PASS` only if exactly one update succeeded and the version went up by exactly one.
- End-to-end with the real server and three clients: one `UPDATE_SUCCESS`, two `UPDATE_CONFLICT`, the server event log shows one `WON` and two `BLOCKED`, and all three tables show the winner's row.

## 6. Distributed prototype

### Deployment

| Computer | Runs |
|---|---|
| 1 | MySQL (schema `crisissync_proto`) + `G7_Prototype_Server.jar` (server monitor + event log) |
| 2, 3, 4 | `G7_Prototype_Client.jar` – the connect screen asks for the server IP and port (no hard-coded localhost) |

- `G7_Prototype_Client.jar` = `client.*` + `common.*` + `ocsf.client` + JavaFX
- `G7_Prototype_Server.jar` = `server.*` + `common.*` + `ocsf.server` + JavaFX + MySQL Connector/J

Build and run instructions: [`Assignment2/prototype/README.md`](Assignment2/prototype/README.md).

### Packages and classes

| Package | Classes |
|---|---|
| `client.boundary` | `ConnectScreen`, `EquipmentTableScreen`, `StatusUpdatePanel` |
| `client.control` | `CrisisSyncClient` (extends `AbstractClient`), `ClientContext`, `EquipmentClientController`, `StatusUpdateClientController`, `EquipmentView`, `StatusUpdateView`, `EquipmentRow` |
| `common.entity` | `Equipment`, `EquipmentStatus` |
| `common.protocol` | `Message`, `MessageType`, `StatusUpdateRequest`, `UpdateResult` |
| `server.boundary` | `ServerMonitorScreen`, `EventLogPanel` |
| `server.control` | `CrisisSyncServer` (extends `AbstractServer`), `ConnectionTracker`, `EquipmentQueryController`, `EquipmentUpdateController`, `BroadcastController`, `EventLog`, `ServerEvents`, `ServerEventListener`, `ClientInfo`, `LogEntry` |
| `server.dao` | `DBConnection`, `EquipmentDAO`, `EquipmentUpdateDAO` |

`CrisisSyncServer` only routes messages to the controllers; it contains no business logic.

### Protocol

| Message | Direction | Payload |
|---|---|---|
| `GET_EQUIPMENT_LIST` | client → server | – |
| `EQUIPMENT_LIST` | server → client | `ArrayList<Equipment>` |
| `UPDATE_STATUS` | client → server | `StatusUpdateRequest` (id, new status, new station, expected version) |
| `UPDATE_SUCCESS` | server → requesting client | `UpdateResult` (SUCCESS, updated row) |
| `UPDATE_CONFLICT` | server → requesting client | `UpdateResult` (CONFLICT, current row) |
| `EQUIPMENT_UPDATED` | server → all clients | `Equipment` |
| `ERROR` | server → client | error text |

### Defense scenario

1. Connect and disconnect a client – the server monitor shows its IP, host name and CONNECTED / DISCONNECTED.
2. Read – the client table loads; the server activity list shows the `SELECT`.
3. Write – change the status of an item; all clients update live; check the row in MySQL Workbench (status, station, `last_status_update`, `version`).
4. Race Condition – three clients update equipment 101 at the same moment: one `WON`, two `BLOCKED` in the event log; only the winner's change is in the database.
