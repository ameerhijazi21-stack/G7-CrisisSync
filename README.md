# G7-CrisisSync

Group 7 – Engineering Methods for Software Systems Development (61756), ORT Braude College.

CrisisSync is an emergency-management system: events, task dependency trees (DAG), all-or-nothing resource reservation, live status by server push, settlement with an external clearing system, and monthly SLA and utilization reports.

**Stack:** Java, JavaFX desktop client, OCSF over TCP/IP, MySQL (JDBC), Visual Paradigm 18.1 + PlantUML.

## Team

| Member | GitHub |
|---|---|
| Ameer Hijazi | ameerhijazi21-stack |
| Ayham Awad | Aihamx28 |
| Oudai Jumaa | OudaiJumaa212 |
| Mohamed Diab | mohameddiab2 |

## Repository structure

```
Assignment1/                 Use case model and requirements (submitted)
  REQUIREMENTS.md
  UseCase_Specifications.md
  CrisisSync_UseCase.puml
  drafts/                    working drafts
Assignment2/                 UML model (ECB), distributed prototype, SCRUM
  TASKS.md                   who does what
  diagrams/
    activity/                Activity diagrams (Ayham)
    class/                   Class diagram, ECB (Oudai)
    sequence/                Sequence diagrams (Ameer)
    package/                 Package diagram (Mohamed)
  prototype/                 Maven project: 1 server + 3 clients (see prototype/README.md)
ARCHITECTURE.md              (Assignment 2) architecture and diagrams
SPRINT_BACKLOG.md            (Assignment 2) SCRUM sprints
```

## How we work

1. Each member works in his own branch:
   `feature/mohamed-connect-view`, `feature/ameer-update-broadcast`, `feature/ayham-race-condition`, `feature/oudai-architecture`.
2. Only change the files that say `OWNER: <your name>`. Files marked `SHARED FILE` change only after telling the group.
3. Commit often with clear messages – every member's commits are graded.
4. When your part works, open a Pull Request into `main`.
5. Never commit passwords (pass the MySQL password with `-Ddb.password=...`).
