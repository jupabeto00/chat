# Plan de Estudio: Chat con WebSocket en Spring Boot

## 1. Fundamentos previos
Antes de tocar Spring Boot, necesitas comprender:
- **HTTP vs WebSocket**  
  - Diferencias en el modelo de comunicación (request/response vs conexión persistente).
  - Concepto de full-duplex.
- **Protocolos y formatos de datos**  
  - JSON como formato base.
  - STOMP (protocolo de mensajería sobre WebSocket) y por qué se usa en Spring.
- **Eventos y asincronía**  
  - Cómo manejar mensajes entrantes y salientes de forma concurrente.

📚 **Recursos:**
- [MDN - WebSockets](https://developer.mozilla.org/es/docs/Web/API/WebSockets_API)  
- [Spring Docs - WebSocket Overview](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html#websocket)

---

## 2. Base de Spring Boot
Para no trabarte con configuración:
- Creación de proyectos con **Spring Initializr**.
- Configuración de dependencias con Maven/Gradle.
- Controladores REST y WebSocket.
- Configuración básica de **Spring Security**.

📚 **Recursos:**
- [Spring Boot Getting Started](https://spring.io/guides/gs/spring-boot/)  
- [Spring Initializr](https://start.spring.io/)

---

## 3. WebSocket en Spring Boot
Aquí te metes de lleno en el tema:
- Habilitar WebSocket en Spring (`@EnableWebSocketMessageBroker`).
- Configuración de endpoints (`/ws`) y prefijos (`/app`, `/topic`, `/queue`).
- Uso de **SimpMessagingTemplate** para enviar mensajes.
- Subscriptions y publish con STOMP.
- Broadcast de mensajes a todos los suscriptores.
- Manejo de sesiones y desconexiones.

📚 **Recursos:**
- [Spring Guide - Messaging with WebSocket](https://spring.io/guides/gs/messaging-stomp-websocket/)  
- [Baeldung - Guide to WebSockets in Spring](https://www.baeldung.com/websockets-spring)

---

## 4. Autenticación y Autorización
Para chats individuales y grupos necesitas identificar usuarios:
- Autenticación con JWT.
- Interceptar el **handshake** de WebSocket para validar el token.
- Controlar acceso a canales privados (`/user/{id}`) y públicos (`/topic/{roomId}`).

📚 **Recursos:**
- [Baeldung - Secure WebSockets with Spring](https://www.baeldung.com/spring-security-websockets)  
- [Spring Security Reference](https://docs.spring.io/spring-security/reference/)

---

## 5. Persistencia y Modelado
El chat necesita almacenamiento:
- Entidades: **User**, **Message**, **ChatRoom** (público/privado).
- Relación muchos-a-muchos entre usuarios y salas.
- Repositorios con Spring Data JPA.
- Guardar historial de mensajes y recuperarlo al unirse a un chat.

📚 **Recursos:**
- [Spring Data JPA Docs](https://spring.io/projects/spring-data-jpa)  
- [Baeldung - JPA Many-to-Many Relationship](https://www.baeldung.com/jpa-many-to-many)

---

## 6. Manejo de Grupos y Chats Privados
Aquí defines la lógica:
- Creación de salas (públicas o privadas).
- Envío de mensajes a todos en la sala (`/topic/{roomId}`).
- Envío de mensajes privados (`/user/{username}/queue/messages`).
- Lista de usuarios conectados en tiempo real.

📚 **Recursos:**
- [Spring STOMP User Destinations](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html#websocket-stomp-user-destination)

---

## 7. Frontend (Cliente)
Un chat necesita un cliente que consuma el WebSocket:
- Opciones: **React**, **Vue**, o incluso HTML/JS puro con SockJS y Stomp.js.
- Conexión y suscripción a canales.
- Renderizado de mensajes en tiempo real.
- Manejo de reconexiones automáticas.

📚 **Recursos:**
- [STOMP.js GitHub](https://github.com/stomp-js/stompjs)  
- [SockJS Client Docs](https://github.com/sockjs/sockjs-client)

---

## 8. Extras para subir de nivel
- **Historial cargado por páginas** (paginación en JPA).
- **Notificaciones push** cuando llega un mensaje nuevo.
- **WebSocket + Redis** para escalabilidad en múltiples instancias.
- Despliegue en producción con Nginx como proxy para WebSocket.

📚 **Recursos:**
- [Spring WebSocket + Redis](https://www.baeldung.com/spring-websockets-redis)

---

## Orden recomendado de práctica
1. Chat público básico (sin auth, sin persistencia).
2. Agregar autenticación JWT.
3. Implementar chat privado entre 2 usuarios.
4. Agregar salas/grupos.
5. Guardar y recuperar historial.
6. Escalar con Redis y probar en varios clientes.
