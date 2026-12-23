# PortWatch

A lightweight localhost TCP port checker 

## Overview

You start your app and it fails : *connection refused* 

PortWatch answers one question quickly : **is anything accepting connections on the given port?** It knocks on the door , If someone answers , the port is `UP` ,else `DOWN`.

I built this is as a learning project to undersatnd Java sockets.


## Tech stack
 
- Java 21 or newer
- Spring Boot 4.2.1 (Spring Web MVC)
- Maven
- `java.net.Socket`


## Getting started
 
You need JDK 21 or newer, and a network connection for the first build.
 
```bash
git clone https://github.com/YOUR_USERNAME/portwatch.git
cd portwatch
```
 
Run it on Windows:
 
```cmd
mvnw.cmd spring-boot:run
```
 
Or on macOS/Linux:
 
```bash
./mvnw spring-boot:run
```
 
The app starts at `http://localhost:8080`.
 
## Configuration
 
Edit `src/main/resources/application.properties`:
 
```properties
# Ports checked by /api/services
portwatch.ports=8080,9999
 
# Accept requests from this machine only
server.address=127.0.0.1
```
 
Restart the app after any change.
 

## API Endpoints
### Check one port
 
```http
GET /api/check?portNumber=8080
```
 
```json
{ "port": 8080, "status": "UP" }
```
 
### Check the configured ports
 
```http
GET /api/services
```
 
```json
[
  { "port": 8080, "status": "UP" },
  { "port": 9999, "status": "DOWN" }
]
```
 

## Project structure
 
```text
src/main/java/com/amogh/portwatch/
├── PortwatchApplication.java
├── controller/
│   └── PortWatchController.java
├── model/
│   └── PortStatus.java
└── service/
    └── PortWatchService.java
```


## Limitations
 
- It checks `localhost` only. A service listening only on the IPv6 address `::1` may show as `DOWN`.
- `UP` means the port accepts connections, not that the service is healthy.