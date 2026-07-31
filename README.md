# ws-chat-demo

Démo Spring Boot illustrant WebSocket + STOMP avec un broker simple en mémoire.

## Lancer le projet

\`\`\`bash
mvn spring-boot:run
\`\`\`

Puis ouvre http://localhost:8080 dans deux onglets pour tester le chat en temps réel.

## Architecture

- `WebSocketConfig` : configure l'endpoint `/ws` et le broker simple (`/topic`, `/queue`)
- `ChatController` : reçoit les messages via `/app/chat.send` et `/app/chat.addUser`, les republie sur `/topic/public`
- `static/index.html` : client de test utilisant SockJS + stomp.js