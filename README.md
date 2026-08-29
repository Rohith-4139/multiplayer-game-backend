# Multiplayer Game Backend & Matchmaking System

A Spring Boot backend demonstrating core multiplayer-game server concepts:

- Player registration
- Game rooms
- Matchmaking queue
- Concurrent matchmaking
- REST APIs
- WebSocket game-state broadcasting
- Leaderboard tracking
- In-memory state management for a simple demo

## Requirements

- Java 17+
- Maven 3.8+

## Run

```bash
mvn spring-boot:run
```

Server:

`http://localhost:8080`

## REST endpoints

### Register a player

```bash
curl -X POST http://localhost:8080/api/players/register \
  -H "Content-Type: application/json" \
  -d '{"username":"pawan"}'
```

### Queue for matchmaking

```bash
curl -X POST http://localhost:8080/api/matchmaking/queue/pawan
```

Register two players and queue both. The service automatically creates a room when two queued players are available.

### View rooms

```bash
curl http://localhost:8080/api/rooms
```

### Leaderboard

```bash
curl http://localhost:8080/api/leaderboard
```

## WebSocket

Connect a WebSocket client to:

`ws://localhost:8080/ws/game`

Send:

```json
{"roomId":"room-1","player":"pawan","action":"MOVE_RIGHT"}
```

The server broadcasts the received game-state event to connected clients.

## Architecture

Controller -> Service -> In-memory state

The project intentionally avoids an external database so it can run immediately as a portfolio/demo project. PostgreSQL can be added later as a persistence layer.
