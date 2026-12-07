# CrisisSync – distributed prototype (Assignment 2, Part B)

1 server (with MySQL) + 3 clients over OCSF. Live equipment table, status updates broadcast to all clients, Race Condition prevention with optimistic locking (`version` column).

## Setup (once)
1. Install BellSoft Liberica **Full** JDK 25 (includes JavaFX) and MySQL.
2. Run `db/crisissync_proto.sql` in MySQL Workbench on the server computer.
3. Open this folder in IntelliJ IDEA as a Maven project.

## Build
```
mvn package
```
Creates `target/G7_Prototype_Server.jar` and `target/G7_Prototype_Client.jar`.

## Run
Server computer (default port 5555):
```
java -Ddb.password=YOUR_MYSQL_PASSWORD -jar G7_Prototype_Server.jar [port]
```
Each client computer:
```
java -jar G7_Prototype_Client.jar
```
Enter the server computer's IP and the port on the connect screen. All computers must be on the same LAN; allow the port in the server's firewall.

## Packages
| Package | Contents |
|---|---|
| `client.boundary` | `ConnectScreen`, `EquipmentTableScreen`, `StatusUpdatePanel` |
| `client.control` | `CrisisSyncClient` (OCSF), `ClientContext`, `EquipmentClientController`, `StatusUpdateClientController`, `EquipmentView`, `StatusUpdateView`, `EquipmentRow` |
| `common.entity` | `Equipment`, `EquipmentStatus` |
| `common.protocol` | `Message`, `MessageType`, `StatusUpdateRequest`, `UpdateResult` |
| `server.boundary` | `ServerMonitorScreen`, `EventLogPanel` |
| `server.control` | `CrisisSyncServer` (OCSF), `ConnectionTracker`, `EquipmentQueryController`, `EquipmentUpdateController`, `BroadcastController`, `EventLog`, `ServerEvents`, `ServerEventListener`, `ClientInfo`, `LogEntry` |
| `server.dao` | `DBConnection`, `EquipmentDAO`, `EquipmentUpdateDAO` |
| `ocsf.client`, `ocsf.server` | Course OCSF core classes from Tutorial 5 (`braude-ocsf-plus`) – do not edit |
