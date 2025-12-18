# Challenge Backend - Notifications Library

## Descripción

Crear una librería de notificaciones en **Java** que sea **agnóstica a frameworks** y **extensible**.

### Tu objetivo
Diseñar una arquitectura que unifique el envío de notificaciones a través de diferentes canales (Email, Slack, SMS, etc.).

En otras palabras: crear una abstracción que permita enviar notificaciones sin importar el canal, haciendo que cambiar de proveedor (SendGrid, Mailgun, Twilio, etc.) sea transparente para quien usa tu librería.

**Enfoque:** arquitectura y diseño, no conexiones HTTP reales (puedes simular el envío).

> ⚠ IMPORTANTE: Todo el código de ejemplo en este documento es solo referencial. Las decisiones de diseño, arquitectura y software son 100% tuyas. Siéntete libre de implementar la solución como consideres mejor. Los ejemplos solo buscan ilustrar la funcionalidad esperada, no dictar la implementación.

---

## Recordatorio clave

Esto es una **librería**, **NO** una aplicación.

- Debe ser **agnóstica a frameworks** (Spring, Quarkus, etc.).
- **No usar** anotaciones como `@Component`, `@Service`, etc.
- **No usar** archivos externos de configuración (YAML/properties).
- Todo debe configurarse con **código Java puro**.
- Debe poder usarse en cualquier proyecto Java, con o sin framework.

### Sí puedes usar
Librerías utilitarias como:
- Lombok (`@Getter`, `@Builder`)
- Jackson/Gson (JSON)
- SLF4J (logging)
- Apache Commons, etc.

**Lo importante:** que el diseño sea claro, intuitivo y bien justificado.

---

## ¿Qué evaluaremos?

- **Diseño de arquitectura**: ¿la abstracción es clara y extensible?
- **Principios SOLID**: especialmente Open/Closed, Dependency Inversion, Single Responsibility
- **Patrones de diseño**: Factory, Strategy, Builder, etc.
- **Extensibilidad**: ¿es fácil agregar un nuevo canal?
- **Calidad de código**: código limpio y buenas prácticas
- **Testing**: tests unitarios bien diseñados
- **Documentación**: cómo usar y extender la librería

---

## Lo que debes implementar

### Resumen de funcionalidades

Tu librería de notificaciones debe incluir:

- **Interfaz común**: abstracción unificada para todos los canales
- **3 canales obligatorios**: Email, Push Notification, SMS
- **Configuración**: mediante clases Java (no archivos)
- **Manejo de errores**: try/catch y validación de resultados
- **Tests unitarios**: con mocks/simulaciones
- **Documentación**: README con guía de uso y extensión

### Opcional (para destacar)

- Dockerfile (empaqueta librería + ejemplos)
- Notificaciones asíncronas con `CompletableFuture`
- Sistema de reintentos
- Validación de notificaciones (email válido, teléfono válido, etc.)
- Templates de mensajes
- Notificación de estado de envío: Pub/Sub pattern o algún sistema de notificación a canales

---

## 1. Interfaz Común de Notificación

### Lo que debe lograr
- Interfaz unificada para todos los canales
- Mismo código para enviar Email, SMS, Push, etc.
- Facilitar el cambio entre canales sin modificar el código cliente

**Tu decisión:** define la interfaz y métodos que mejor se adapten a tu diseño.

---

## 2. Múltiples Canales de Notificación

### Requisitos
- **Email (obligatorio)**: notificaciones por correo
- **Push Notification (obligatorio)**: notificaciones móviles
- **SMS (obligatorio)**: mensajes de texto
- **Slack (opcional)**: mensajes en workspace

**Tu decisión:** la misma interfaz debe funcionar para todos. Diseña cómo manejar diferencias (ej: Email tiene `subject`, SMS no).

---

## 3. Configuración

### Lo que debe permitir
- Configurar credenciales de proveedores (API keys, tokens, etc.)
- Configuración 100% con código Java (sin YAML/properties)
- Soportar múltiples proveedores por canal (ej: SendGrid o Mailgun para Email)

**Tu decisión:** elige patrón (Builder, Factory, etc.). Debe ser fácil agregar proveedores.

---

## 4. Manejo de Errores

### Lo que debe cubrir
- Distinguir entre errores de validación y errores de envío
- Información clara sobre qué falló
- Fácil de usar con try-catch

**Tu decisión:** define estrategia (excepciones, tipos `Result`, códigos de error, etc.).

---

## 5. Notificaciones Asíncronas (Opcional)

### Lo que debe lograr
- Envío no bloqueante
- Usar `CompletableFuture`
- Permitir envío en lote

**Tu decisión:** si lo implementas, define cómo manejar errores en contexto asíncrono.

---

## Requisitos técnicos

### Obligatorios
- Java 21 o superior
- Build tool: Maven
- 3 canales obligatorios: Email, Push Notification y SMS
- Principios SOLID aplicados correctamente
- Arquitectura extensible (agregar nuevos canales sin modificar código existente)
- Tests unitarios (sin conexiones reales; usa simulaciones/mocks)
- Código limpio y fácil de entender

---

## Sobre el envío real de notificaciones

No necesitas conexiones HTTP reales. Puedes:
- Simular el envío (logs, consola)
- Usar mocks o stubs
- Retornar resultados simulados

**El enfoque está en la arquitectura, no en integraciones reales.**

### Nota importante
Aunque no implementes conexiones reales, **sí debes revisar documentación** de proveedores (SendGrid, Twilio, Firebase Cloud Messaging, etc.) para entender:
- Qué datos necesitan
- Qué formatos esperan
- Qué respuestas devuelven

Tu diseño debe reflejar que entiendes esas APIs y que tu arquitectura sería implementable.

---

## Lo que esperamos recibir

### 1. Código
- Implementación de la librería
- 3 canales obligatorios: Email, Push Notification y SMS
- Tests unitarios bien diseñados
- Ejemplos de uso

> Importante: no necesitas integraciones reales, simula el envío.

### 2. README.md
Escribe un README pensando en otro desarrollador:

- Instalación: ¿Cómo se usa? (Maven/Gradle)
- Quick Start: ejemplo simple
- Configuración: cómo configurar cada canal y proveedor
- Proveedores soportados: lista de integraciones
- API Reference: clases y métodos principales
- Seguridad: mejores prácticas para manejar credenciales
- Docker (si lo usaste): instrucciones de uso

---

## ¿Cómo te evaluaremos?

Nos fijaremos en:
- Diseño de la abstracción: ¿clara y reutilizable?
- Calidad del código: ¿limpio? ¿usa buenos patrones?
- Seguridad: ¿manejo seguro de credenciales?
- Testing: ¿funciona? ¿mocks bien usados?
- Documentación: ¿otro dev puede configurarlo sin ayuda?
- Visión del proyecto: ¿objetivo y dirección claros?

---

## Sobre la completitud

No hay librería 100% terminada. Siempre hay mejoras posibles.

Si no completas todo, también evaluaremos:
- Tu visión del proyecto (hacia dónde va)
- Tu priorización (qué implementaste primero)
- Tu claridad de pensamiento (documentar qué falta y por qué)

Lo importante es comunicar bien el proceso aunque no esté todo implementado.

---

## Dockerfile (Opcional pero valorado)

Si quieres facilitar pruebas, incluye un Dockerfile que:
- Empaquete la librería compilada
- Incluya ejemplos ejecutables
- Permita correr demos sin instalar Java localmente

### Ejemplo básico

```dockerfile
FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app

# Copiar archivos del proyecto
COPY . .

# Compilar la librería (Maven)
RUN ./mvnw clean package -DskipTests

# Ejecutar clase de ejemplos
# Opción 1: Si creaste un Main con ejemplos
CMD ["java", "-cp", "target/notifications-lib-1.0.0.jar", "com.example.notifications.examples.NotificationExamples"]

# Opción 2: Si creaste un módulo de ejemplos separado
# CMD ["java", "-jar", "examples/target/notification-examples.jar"]
