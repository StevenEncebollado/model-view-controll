# Aplicación MVC de Login y Register con Logs

Sistema de autenticación en Java con arquitectura Model-View-Controller, PostgreSQL y logging detallado.

## Requisitos Previos

- **Java 11+** instalado
- **Maven 3.6+** instalado
- **PostgreSQL 12+** instalado y ejecutándose
- **Git** (opcional)

## Estructura del Proyecto

```
LOGS/
├── src/main/java/com/auth/
│   ├── view/          (Interfaz Swing)
│   ├── controller/    (Controladores)
│   ├── service/       (Lógica de negocio)
│   ├── model/         (Entidades)
│   ├── dao/           (Persistencia)
│   ├── utils/         (Utilidades)
│   └── App.java       (Punto de entrada)
├── src/main/resources/log4j2.xml
├── db/init.sql        (Script BD)
├── logs/app.log       (Archivo de logs)
└── pom.xml            (Dependencias Maven)
```

## Configuración de Base de Datos

### 1. Crear base de datos en PostgreSQL

```bash
# Conectarse a PostgreSQL
psql -U postgres

# Crear base de datos
CREATE DATABASE auth_db;

# Conectarse a la BD
\c auth_db

# Ejecutar script de inicialización
\i /ruta/a/db/init.sql
```

### 2. Configurar credenciales en DatabaseConnection.java

Si usas credenciales diferentes, edita `src/main/java/com/auth/dao/DatabaseConnection.java`:

```java
private static final String URL = "jdbc:postgresql://localhost:5432/auth_db";
private static final String USER = "tu_usuario";
private static final String PASSWORD = "tu_contraseña";
```

## Instalación y Ejecución

### 1. Compilar el proyecto

```bash
cd /ruta/al/proyecto
mvn clean install
```

### 2. Ejecutar la aplicación

```bash
mvn exec:java -Dexec.mainClass="com.auth.App"


mvn "exec:java" "-Dexec.mainClass=com.auth.App" #Powershell
```

## Uso de la Aplicación

### Login
1. Abre la aplicación
2. Ingresa usuario y contraseña
3. Si las credenciales son correctas, accedes al panel principal

### Registro
1. Desde la pantalla de login, haz clic en "Registrarse"
2. Completa el formulario con:
   - **Usuario**: 3-50 caracteres, solo alfanuméricos y guiones bajos
   - **Email**: Email válido
   - **Contraseña**: Mínimo 6 caracteres
   - **Confirmar Contraseña**: Debe coincidir

### Cierre de Sesión
En el panel principal, haz clic en "Cerrar Sesión"

## Logging

Todos los eventos se registran en `logs/app.log`:

- **Intentos de login** (exitosos y fallidos)
- **Registros de nuevos usuarios**
- **Errores y excepciones**
- **Acciones generales del usuario**

### Ejemplo de log:
```
2026-05-25 14:30:45 [main] INFO  App - === APLICACIÓN INICIADA ===
2026-05-25 14:31:02 [main] INFO  LoggerUtil - ACTION - APP_START: LoginFrame inicializado exitosamente
2026-05-25 14:31:15 [main] INFO  LoggerUtil - LOGIN_SUCCESS - Usuario: juan
2026-05-25 14:32:00 [main] INFO  LoggerUtil - ACTION - LOGOUT: juan
```

## Arquitectura

### Flujo de Datos: Vista → Controlador → Servicio → DAO → BD

```
LoginFrame (Vista)
    ↓ (evento de botón)
AuthController (Controlador)
    ↓ (llamada a método)
AuthService (Servicio/Lógica)
    ↓ (operaciones de BD)
UserDAO (DAO/Persistencia)
    ↓ (query SQL)
PostgreSQL (Base de Datos)
    ↓ (registra en tabla logs)
LoggerUtil (Logger)
    ↓ (escribe evento)
app.log (Archivo de logs)
```

## Clases Principales

| Clase | Responsabilidad |
|-------|-----------------|
| **App.java** | Punto de entrada de la aplicación |
| **LoginFrame.java** | Interfaz de login (Swing) |
| **RegisterFrame.java** | Interfaz de registro (Swing) |
| **MainFrame.java** | Panel principal post-login |
| **AuthController.java** | Controla flujo de autenticación |
| **AuthService.java** | Lógica de negocio (login/register) |
| **UserDAO.java** | Acceso a datos de usuarios |
| **DatabaseConnection.java** | Gestión de conexiones a BD |
| **User.java** | Modelo de Usuario |
| **PasswordUtils.java** | Validación y encriptación de contraseñas |
| **LoggerUtil.java** | Utilidades de logging |

## Seguridad

- **Contraseñas**: Se encriptan con BCrypt antes de guardar
- **Validación**: Usuario, email y contraseña son validados antes de guardar
- **Logs**: Todos los intentos se registran para auditoría

### Error: "Connection refused"
- Verifica que PostgreSQL esté ejecutándose
- Comprueba las credenciales en DatabaseConnection.java

### Error: "Driver not found"
- Ejecuta `mvn clean install` para descargar dependencias

### Error: "Table does not exist"
- Ejecuta el script `db/init.sql` en PostgreSQL
