# Assignment 2 – Task split (Group 7)

Due: Thu 17.12 08:30 on Moodle (`G7_Assignment2.zip`). Defense on 17.12 – all four members, each one is tested personally on the code.

**Rule:** everyone works only in **his own files** and **his own branch**. The shared files (Stage 0) are already on `main` and must not change without telling the group. Each file says `OWNER: <name>` or `SHARED FILE` at the top. Search for `TODO (<your name>)` to find your work.

Target: own part finished and pushed by **13.12**. Integration day: **14–15.12**.

## Part A – UML (already split)

| Member | Diagram |
|---|---|
| Ayham | 2 Activity diagrams |
| Oudai | Class diagram (ECB) |
| Ameer | 2 Sequence diagrams |
| Mohamed | Package diagram |

## Stage 0 – shared skeleton (done, on `main`)

`Assignment2/prototype/` – Maven project, compiles. Packages follow the Package Diagram: `client.boundary`, `client.control`, `common.entity`, `common.protocol`, `server.boundary`, `server.control`, `server.dao`.

Message types (do not rename): `GET_EQUIPMENT_LIST, EQUIPMENT_LIST, UPDATE_STATUS, UPDATE_SUCCESS, UPDATE_CONFLICT, EQUIPMENT_UPDATED, ERROR`.

Controllers never call screens directly – screens implement `EquipmentView`, `StatusUpdateView`, `ServerEventListener` (Observer).

**Everyone, once:** run `db/crisissync_proto.sql` in MySQL Workbench and open `Assignment2/prototype` in IntelliJ as a Maven project with Liberica Full JDK 25. OCSF is already included (the 3 core classes from Tutorial 5 in `src/main/java/ocsf` – do not edit them).

---

## Mohamed – branch `feature/mohamed-connect-view`
Connect + read + server monitor (defense steps 1–2: connect/disconnect, read).

| File | What to do |
|---|---|
| `client/boundary/ConnectScreen.java` | IP + port fields (no hard-coded localhost), Connect button, error label. On success open `EquipmentTableScreen`. |
| `client/boundary/EquipmentTableScreen.java` | `TableView<EquipmentRow>` with all columns, selection → `updatePanel.setSelectedRow(row)`, Ameer's panel at the bottom, `showEquipmentList`, `updateRow`, `showError`. |
| `client/control/EquipmentClientController.java` | `requestEquipmentList()`, `handleEquipmentList()`. |
| `server/control/EquipmentQueryController.java` | `getAllEquipment()` → DAO. |
| `server/dao/EquipmentDAO.java` | `findAll()` with PreparedStatement. |
| `server/control/ConnectionTracker.java` | IP + host name on connect, mark DISCONNECTED on disconnect, fire `ServerEvents.fireClientStatusChanged`. |
| `server/boundary/ServerMonitorScreen.java` | Table: IP, Host Name, CONNECTED/DISCONNECTED, live. |

Test alone: server + 2 clients on your computer; connect, disconnect, see the monitor change and the table fill.

## Ameer – branch `feature/ameer-update-broadcast`
Update + live sync (defense step 3: write + live sync).

| File | What to do |
|---|---|
| `client/boundary/StatusUpdatePanel.java` | Status ComboBox, station TextField, Save button, green success label, conflict Alert. |
| `client/control/StatusUpdateClientController.java` | `requestUpdate()` sends `UPDATE_STATUS`, `handleUpdateResult()`, `handleEquipmentUpdated()` → `updateRow`. |
| `server/control/BroadcastController.java` | `sendToAllClients(EQUIPMENT_UPDATED)`. |
| `/SPRINT_BACKLOG.md` (repo root) | Group number; for each member full name, ID, college email; Product Owner + Scrum Master; responsibility areas; Product Backlog up to Assignment 3; per sprint: Goal, tasks, hours, owner, status (Done / Carried over). Each member sends you his rows. |

Test alone: `EquipmentUpdateController` currently returns a fake success, so two clients already show the broadcast.

## Ayham – branch `feature/ayham-race-condition`
Race Condition prevention + event log (defense step 4: 3 clients on item 101).

| File | What to do |
|---|---|
| `server/dao/EquipmentUpdateDAO.java` | Optimistic `UPDATE ... SET ..., version = version + 1, last_status_update = NOW() WHERE equipment_id = ? AND version = ?` → rows; `findById()`. |
| `server/control/EquipmentUpdateController.java` | rows 1 → `success` + `EventLog.logWon`; rows 0 → `conflict` + `EventLog.logBlocked`. Delete the temporary fake. |
| `server/control/EventLog.java` | Build `LogEntry`, fire `ServerEvents.fireEventLogged`. |
| `server/boundary/EventLogPanel.java` | Live list of log entries on the server window. |
| `src/test/java/server/RaceConditionCheck.java` | 3 threads, same version, item 101 → exactly one success. |
| `Assignment2/diagrams/activity/` | `AD1_ReserveResources.puml/.png`, `AD2_SlaReport.puml/.png`. |

Test alone: run `RaceConditionCheck`, then check in Workbench that the version rose by one only.

## Oudai – branch `feature/oudai-architecture`
Documentation + model file + build.

| File | What to do |
|---|---|
| `/ARCHITECTURE.md` (repo root) | Group details + responsibility table; PNG of every diagram (paths below); Design Pattern explanation (where, which requirement); Race Condition mechanism (optimistic locking, the SQL above). Reuse `Assignment2/diagrams/package/ARCHITECTURE_section.md`. |
| `Assignment2/diagrams/class/G7_ClassDiagram.png` | Export of the Class diagram. |
| `G7_Assignment2.vpp` | One model file with all diagrams (Activity, Class, Sequence, Package). |
| `Assignment2/prototype/README.md` | Keep the run instructions up to date. |

Diagram paths for ARCHITECTURE.md:
- `Assignment2/diagrams/activity/AD1_ReserveResources.png`, `AD2_SlaReport.png` (Ayham)
- `Assignment2/diagrams/class/G7_ClassDiagram.png` (Oudai)
- `Assignment2/diagrams/sequence/SD1_ReserveResourcePackage.png`, `SD2_GenerateViewSlaReport.png` (Ameer, uploaded)
- `Assignment2/diagrams/package/G7_PackageDiagram.png` (Mohamed, uploaded)

---

## Integration day (14–15.12, everyone)
1. Merge the four branches into `main`.
2. `mvn package` in `Assignment2/prototype` → `target/G7_Prototype_Server.jar`, `target/G7_Prototype_Client.jar`.
3. Test on 4 computers following the defense scenario.
4. Zip 5 files, no folders: `G7_Assignment2.vpp`, `SPRINT_BACKLOG.md`, `ARCHITECTURE.md`, `G7_Prototype_Server.jar`, `G7_Prototype_Client.jar` → `G7_Assignment2.zip`. One member submits with the GitHub link; check status is "Submitted".

Everyone: several real commits each (graded), and read all the code before the defense.
