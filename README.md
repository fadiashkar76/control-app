# RobotControlApp Backend

This repository now includes a Ktor-based backend server module at `:server` to support the Kotlin frontend app.

## Run the server

```bash
# From the project root
./gradlew :server:run
```

The server starts on `http://localhost:8080`.

## API Endpoints

- GET `/health`
  - Response: `{ "status": "ok" }`

- POST `/controls`
  - Body:
    ```json
    { "left": 0.5, "right": 0.5 }
    ```
  - Response: `{ "accepted": true }`

- POST `/targets/search`
  - Body:
    ```json
    { "query": "alpha" }
    ```
  - Response example:
    ```json
    [ { "id": "1", "name": "alpha Alpha" }, { "id": "2", "name": "alpha Beta" } ]
    ```

- GET `/stats`
  - Response:
    ```json
    { "batteryPercent": 63, "distanceMeters": 1200, "operationSeconds": 4980 }
    ```

- GET `/camera/frame`
  - Response: PNG image bytes (1x1 pixel placeholder)

## CORS

CORS is enabled for all hosts to allow local development with the Android app.

## Notes

- State is in-memory only and resets on restart.
- Adjust port via `PORT` environment variable.