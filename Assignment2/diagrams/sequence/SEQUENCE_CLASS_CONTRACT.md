# Classes and methods required by the Sequence Diagrams (Group 7)

Every lifeline in SD1 / SD2 must be a class in the ECB Class Diagram,
and every message must match a method name + parameters below.
Give this list to whoever draws the Class Diagram.

## client.boundary
| Class | Stereotype | Methods |
|---|---|---|
| ReservationScreen | boundary | selectTask(taskId), selectResources(resourceIds), clickReserve(), clickCancelTask(taskId), refreshTask(task), showReservationSuccess(task), showConflictAlert(takenResources) |
| TaskCompletionScreen | boundary | clickReportCompletion(taskId) |
| ReportScreen | boundary | openReports(), selectMonth(month), showReportList(reports), showSlaReport(report), showError(message) |

## client.control
| Class | Stereotype | Methods |
|---|---|---|
| ReservationClientController | control | requestReservation(taskId, resourceIds), requestTaskCancellation(taskId), requestTaskCompletion(taskId), handleServerMessage(msg) |
| ReportClientController | control | requestReportList(), requestSlaReport(month), handleServerMessage(msg) |
| CrisisSyncClient | control, extends AbstractClient (OCSF) | handleMessageFromServer(msg); sendToServer(msg) inherited |

## server.control
| Class | Stereotype | Methods |
|---|---|---|
| CrisisSyncServer | control, extends AbstractServer (OCSF) | handleMessageFromClient(msg, client); sendToAllClients(msg), sendToClient inherited |
| ReservationController | control | reservePackage(taskId, resourceIds, userId) : ReservationResult, cancelTask(taskId, userId) : ReservationResult, completeTask(taskId, userId) : ReservationResult |
| ReportController | control | generateSlaReport(month), getStoredReports(userId) : List<SlaReport>, getSlaReport(month, userId) : ReportResult |
| SlaReportGenerator | control (Strategy: implements ReportGenerator) | generate(month) : SlaReport, calculateHandlingTime(event) : Duration |
| MonthlyScheduler | control | (triggers generateSlaReport on the 1st, 02:00) |

## server.dao
| Class | Methods |
|---|---|
| TaskDAO | beginTransaction(), lockTask(taskId) : Task, findDependentTasks(taskId) : List<Task>, updateDependentTasks(taskId), commit(), rollback() |
| ResourceDAO | lockResources(resourceIds) : List<Resource>, markReserved(resourceIds, taskId), releaseResources(taskId) |
| EventDAO | findClosedEventsWithCompletedTask(month) : List<Event> |
| ReportDAO | saveReport(report), findReport(month) : SlaReport, findAllReports() : List<SlaReport> |

## common.entity / common.protocol
| Class | Stereotype | Methods / attributes |
|---|---|---|
| Task | entity | state : TaskState; activate(), cancel(), complete(time) |
| Resource | entity | status : ResourceStatus |
| AssignmentRecord | entity | AssignmentRecord(taskId, resourceId, start), close(end) |
| Event | entity | openedAt, closedAt, type : EventType |
| SlaReport | entity | SlaReport(month, statsByType), setMessage(text) |
| Message | entity | Message(type : MessageType, payload) |
| ReservationResult | entity | status : ResultStatus (SUCCESS, CONFLICT, CANCELLED, COMPLETED, REJECTED), task, takenResources |
| ReportResult | entity | status (OK, UNAUTHORIZED, INVALID_MONTH), report, message |

## Enums
- TaskState: BLOCKED, READY, ACTIVE, COMPLETED, CANCELLED
- ResourceStatus: AVAILABLE, RESERVED, UNAVAILABLE, FAULTY
- MessageType: RESERVE_PACKAGE, CANCEL_TASK, COMPLETE_TASK, TASK_UPDATED, RESERVATION_CONFLICT, COMPLETION_REJECTED, GET_REPORT_LIST, REPORT_LIST, GET_SLA_REPORT, SLA_REPORT_RESULT
- UserRole: SYSTEM_ADMINISTRATOR, LOGISTICS_OFFICER, DISPATCHER, FIELD_COMMANDER, FIELD_CREW_MEMBER
