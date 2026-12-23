# PortWatch

A lightweight localhost TCP port monitoring utility 

## Overview

PortWatch helps developers check whether services on their own machine are accepting TCP connections. It is intended for local development environments, such as checking PostgreSQL, Redis, or other locally running services.

## Planned Features

- Check whether a specified localhost TCP port is reachable.
- Check the status of a configured list of localhost ports.
- Return simple `UP` or `DOWN` results as JSON.
- Configure monitored ports without a database.


## API Endpoints

### Check a single port

```http
GET /api/check?portNumber=5432
```

### Check configured ports

```http
GET /api/services
```



## Project Structure (Planned)

```text
src/main/java/com/amogh/portwatch/
├── PortwatchApplication.java
├── controller/
│   └── PortController.java
└── service/
    └── PortService.java

