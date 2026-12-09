## Package Diagram

![CrisisSync Package Diagram](Assignment2/diagrams/package/G7_PackageDiagram.png)

The system is split into three top-level packages that follow the ECB layers, plus the infrastructure libraries.

| Package | Layer | Contents | Depends on |
|---|---|---|---|
| `client.boundary` | UI (JavaFX screens) | `ReservationScreen`, `TaskCompletionScreen`, `ReportScreen` | `client.control`, `common.entity`, `javafx` |
| `client.control` | Client control + OCSF client | `CrisisSyncClient` (extends `AbstractClient`), `ReservationClientController`, `ReportClientController`, `ReservationView`, `ReportView` | `common.protocol`, `common.entity`, `ocsf.client` |
| `common.protocol` | Shared messages | `Message`, `ReservationResult`, `ReportResult`, enums `MessageType`, `ResultStatus` | `common.entity` |
| `common.entity` | Shared domain model | `Task`, `Resource`, `Event`, `AssignmentRecord`, `SlaReport`, enums `TaskState`, `ResourceStatus`, `UserRole`, `EventType` | – |
| `server.boundary` | Server monitor UI | `ServerMonitorScreen` (connected clients, concurrency and audit log) | `server.control`, `javafx` |
| `server.control` | Server control + OCSF server | `CrisisSyncServer` (extends `AbstractServer`), `ReservationController`, `ReportController`, `SlaReportGenerator`, `ReportGenerator` (Strategy interface), `ServerEventListener` | `server.dao`, `common.protocol`, `common.entity`, `ocsf.server` |
| `server.dao` | Data access (JDBC) | `TaskDAO`, `ResourceDAO`, `EventDAO`, `ReportDAO` | `common.entity`, `jdbc` («access») |

### Layering rules

1. **Downward dependencies only.** Every dependency goes from a higher layer to a lower one: boundary → control → dao / common → libraries. The dependency graph has no cycles.
2. **ECB separation.** Boundary packages call only their control package. They import `common.entity` only to display the objects the controllers pass to them (for example, a screen receives a `Task` to show it, as in the Class and Sequence diagrams). They never depend on `server.dao` or `jdbc`.
3. **Exclusive database access.** Only `server.dao` uses JDBC, through a private «access» dependency. Clients reach MySQL only through OCSF messages to the server.
4. **Shared common layer.** `common.entity` and `common.protocol` do not depend on any client or server package, so both JARs include them.
5. **No upward calls (Observer).** Controllers notify screens through the `ReservationView`, `ReportView` and `ServerEventListener` interfaces, which the screens implement. A live OCSF broadcast (`sendToAllClients`) therefore reaches the JavaFX screens without `control` importing `boundary`.

### «import» vs «access»

- **«import»** (public import): the imported names are part of the importing package's public interface. For example, `ReservationClientController` handles `Task` objects from `common.entity`.
- **«access»** (private import): the names are used only internally. `server.dao` hides JDBC behind its DAO methods, so no other package sees `java.sql`.

### Deployment

- `G7_Prototype_Client.jar` = `client.*` + `common.*` + `ocsf.client` + JavaFX
- `G7_Prototype_Server.jar` = `server.*` + `common.*` + `ocsf.server` + JavaFX + MySQL Connector/J
