DSY1105 – Proyecto Semestral
## Gestión móvil de oportunidades y activaciones corporativas

Aplicación móvil desarrollada para la asignatura **DSY1105 – Desarrollo de Aplicaciones Móviles**.

El proyecto permite gestionar oportunidades comerciales, organizaciones, contactos, activaciones y resultados desde una aplicación Android desarrollada con **Kotlin, Jetpack Compose, Material 3 y arquitectura MVVM**.

La solución integra persistencia local mediante **Room**, un backend propio desarrollado con **Spring Boot**, persistencia remota en **MongoDB Atlas**, consumo mediante **Retrofit** y una API externa de feriados de Chile.

---

## Integrantes

- María Pía Sepúlveda
- Luis Veas

---

# Tecnologías utilizadas

## Aplicación Android

- Kotlin
- Jetpack Compose
- Material 3
- Arquitectura MVVM
- State / StateFlow
- Room
- Retrofit
- Coroutines
- CameraX
- FileProvider
- Activity Result API
- Lectura y generación de códigos QR
- AnimatedVisibility
- animateDpAsState

## Backend

- Kotlin
- Spring Boot 3
- Maven
- REST API
- MongoDB Atlas

## Pruebas

- JUnit
- Kotest
- MockK
- Kotlin Coroutines Test
- Compose UI Test

---

# Arquitectura

La aplicación utiliza arquitectura **MVVM (Model – View – ViewModel)**, separando responsabilidades entre interfaz, lógica de presentación y acceso a datos.

Flujo principal:

```text
Pantalla Compose
      ↓
ViewModel / UiState
      ↓
Repository
      ↓
DAO / Room
```

Para el catálogo remoto de eventos:

```text
Android
   ↓
Retrofit
   ↓
Spring Boot
   ↓
MongoDB Atlas
```

Para la API externa:

```text
Android
   ↓
Retrofit
   ↓
Nager.Date API
```

---

# Funcionalidades principales

## Autenticación y cuenta de usuario

La aplicación permite:

- iniciar sesión;
- registrar nuevos usuarios;
- validar credenciales;
- mantener usuarios almacenados localmente;
- controlar usuarios activos e inactivos;
- recuperar y cambiar la contraseña mediante correo registrado;
- modificar el perfil personal;
- editar nombre, correo, área y contraseña propia;
- conservar el rol y estado de cuenta fuera de la edición personal;
- trabajar con permisos diferenciados según perfil.

### Perfiles disponibles

- Ejecutivo Comercial
- Supervisor Comercial
- Gestión de Activaciones
- Marketing

Las reglas de acceso no dependen únicamente de la interfaz. Los permisos también son validados desde la capa de datos correspondiente.

---

# Gestión de oportunidades

El módulo de oportunidades permite:

- crear oportunidades;
- visualizar oportunidades;
- editar oportunidades;
- eliminar oportunidades cuando corresponde según permisos;
- modificar su estado;
- seleccionar prioridad;
- seleccionar potencial;
- asociar organizaciones;
- asociar contactos;
- registrar evidencia fotográfica;
- utilizar la cámara del dispositivo;
- mantener persistencia mediante Room.

Estados principales:

- Pendiente
- En gestión
- Confirmada
- Descartada

---

# Organizaciones

El módulo permite administrar organizaciones relacionadas con las oportunidades comerciales.

Incluye:

- creación;
- listado;
- edición;
- eliminación;
- validaciones;
- persistencia mediante Room.

---

# Contactos

Permite registrar contactos asociados a organizaciones.

Incluye:

- creación;
- edición;
- eliminación;
- filtros;
- validación de correo;
- validación de teléfono;
- asociación con organizaciones.

---

# Seguimientos

Permite registrar acciones realizadas sobre una oportunidad.

Entre ellas:

- llamadas;
- reuniones;
- correos;
- contacto relacionado;
- resultado de la acción;
- próxima acción;
- próxima fecha de seguimiento;
- observaciones.

El sistema valída que una próxima fecha de seguimiento no sea anterior a la fecha de la acción realizada.

---

# Activaciones

Las oportunidades confirmadas pueden utilizarse para generar activaciones.

El módulo permite:

- seleccionar oportunidades confirmadas;
- asignar responsables;
- registrar información de la activación;
- actualizar activaciones;
- eliminar registros cuando corresponde;
- controlar permisos según perfil.

---

# Resultados

Permite registrar el resultado obtenido después de una activación.

Se pueden almacenar:

- activación asociada;
- resultado;
- cantidad de contactos generados;
- evidencia;
- observaciones.

---

# Gestión de usuarios

El perfil Supervisor Comercial puede gestionar las cuentas del sistema.

Entre las funciones implementadas se encuentran:

- consultar usuarios;
- cambiar perfiles;
- activar o desactivar cuentas;
- impedir que el sistema quede sin un supervisor activo.

El usuario común puede modificar sus propios datos mediante **Mi perfil**, pero no puede cambiar por sí mismo su rol ni el estado de su cuenta.

---

# Catálogo remoto de eventos

La aplicación incorpora un catálogo de eventos almacenado en **MongoDB Atlas**.

La comunicación se realiza mediante un microservicio desarrollado con **Spring Boot**.

```text
Aplicación Android
       ↓
    Retrofit
       ↓
Spring Boot REST API
       ↓
 MongoDB Atlas
```

Desde la aplicación se realizan operaciones CRUD remotas.

## Endpoints implementados

### Consultar eventos

```http
GET /eventos
```

### Consultar evento por ID

```http
GET /eventos/{id}
```

### Crear evento

```http
POST /eventos
```

### Actualizar evento

```http
PUT /eventos/{id}
```

### Eliminar evento

```http
DELETE /eventos/{id}
```

Algunas operaciones utilizan los encabezados:

```text
X-Perfil
X-Usuario-Id
```

Para identificar al usuario que realiza la operación y aplicar las reglas de autorización.

---

# MongoDB Atlas

El microservicio utiliza **MongoDB Atlas** como base de datos remota.

Base utilizada:

```text
dsy1105_equipo1
```

Colección principal:

```text
eventos
```

La URI de conexión se mantiene fuera del repositorio público mediante configuración local.

El backend utiliza:

```text
backend/src/main/resources/application-local.properties
```

Las credenciales privadas y la URI de MongoDB Atlas no se publican en GitHub.

---

# API externa

Además del microservicio propio, la aplicación consume una API pública externa.

## Nager.Date

Servicio utilizado:

```text
Nager.Date Public Holidays API
```

La aplicación consulta los feriados oficiales de Chile.

Ejemplo:

```http
GET /api/v3/PublicHolidays/2026/CL
```

Esta información se utiliza como apoyo para la planificación de eventos y oportunidades comerciales.

La API externa se consume directamente desde Android mediante Retrofit.

## Diferencia entre servicios

### Microservicio propio

```text
Android → Retrofit → Spring Boot → MongoDB Atlas
```

El equipo controla:

- backend;
- endpoints;
- reglas de negocio;
- persistencia remota.

### API externa

```text
Android → Retrofit → Nager.Date
```

Es un servicio público externo utilizado como fuente de información.

---

# Recursos nativos

La aplicación integra recursos nativos del dispositivo y gestiona sus permisos en tiempo de ejecución.

## Cámara

La cámara se utiliza para registrar evidencia fotográfica.

Tecnologías utilizadas:

- permiso `CAMERA`;
- CameraX;
- FileProvider;
- Activity Result API;
- `TakePicture()`.

## Código QR

La aplicación incorpora lectura y generación de códigos QR como recurso complementario.

El lector utiliza CameraX y la cámara trasera vinculada al ciclo de vida de la aplicación.

---

# Animaciones

La aplicación incorpora animaciones funcionales para mejorar la retroalimentación visual.

Entre las implementaciones utilizadas se encuentran:

- `AnimatedVisibility` en formularios;
- `animateDpAsState` en componentes de la pantalla de oportunidades.

Estas animaciones permiten mostrar cambios de estado de manera más fluida y evitar transiciones visuales bruscas.

---

# Persistencia local

La aplicación utiliza **Room** como base de datos local.

Principales componentes:

```text
Entity
DAO
Repository
ViewModel
Screen
```

La información almacenada localmente permanece disponible después de cerrar y volver a abrir la aplicación.

La recuperación de contraseña y la modificación de perfil reutilizan esta persistencia local mediante `UsuarioDao` y `UsuarioRepository`.

---

# Pruebas

Para la demostración final se dejaron verificadas dos pruebas de interfaz y dos pruebas de ViewModel.

## Pruebas UI / View

- `CampoTextoTest`
- `CatalogoScreenTest`

## Pruebas ViewModel

- `CatalogoViewModelTest`
- `EventoViewModelTest`

Las pruebas utilizan herramientas como JUnit, Kotest, MockK, Coroutines Test y Compose UI Test según corresponda.

### Ejecutar `CatalogoViewModelTest`

```powershell
.\gradlew.bat testDebugUnitTest --tests "com.duoc.dsy1105.viewmodel.CatalogoViewModelTest"
```

### Ejecutar `EventoViewModelTest`

```powershell
.\gradlew.bat testDebugUnitTest --tests "com.duoc.dsy1105.viewmodel.EventoViewModelTest"
```

Durante la validación final ambos comandos terminaron con:

```text
BUILD SUCCESSFUL
```

Los tests instrumentados fueron validados utilizando un emulador **Pixel 8 API 34**.

---

# Pruebas del backend

El backend cuenta con pruebas automatizadas.

También se incluye:

```text
EJECUTAR_TESTS_BACKEND.bat
```

Resultado de referencia validado durante QA:

```text
Tests run: 5
Failures: 0
Errors: 0
Skipped: 0
BUILD SUCCESS
```

---

# Compatibilidad Java

El proyecto fue validado con **Java 25**.

Prueba realizada con:

```text
Eclipse Temurin 25.0.2 LTS
Gradle 9.2.1
```

La aplicación Android fue compilada utilizando Java 25 y finalizó correctamente con:

```text
BUILD SUCCESSFUL
```

El backend Spring Boot también fue compilado con Java 25 mediante Maven Wrapper y finalizó con:

```text
BUILD SUCCESS
```

El proyecto mantiene compatibilidad con Java 21 o superior dentro del entorno configurado.

---

# Ejecutar el backend

Desde la raíz del proyecto puede utilizarse:

```text
INICIAR_BACKEND.bat
```

También puede iniciarse manualmente:

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

Cuando el backend inicia correctamente debe aparecer:

```text
Tomcat started on port 8080
Started BackendApplicationKt
```

El catálogo puede comprobarse desde el computador mediante:

```text
http://localhost:8080/eventos
```

---

# Ejecución con emulador Android

La configuración utilizada para la evaluación final es:

```text
Pixel 8
Android 14
API 34
x86_64
Google APIs
```

El emulador Android accede al backend que se ejecuta en el computador mediante:

```text
http://10.0.2.2:8080/
```

Esta dirección se encuentra configurada en `RetrofitInstance.kt`.

## Flujo recomendado

1. Abrir el proyecto en Android Studio.
2. Levantar Spring Boot.
3. Esperar `Started BackendApplicationKt`.
4. Iniciar el emulador Pixel 8 API 34.
5. Ejecutar la aplicación.
6. Iniciar sesión.
7. Abrir el catálogo remoto.
8. Verificar datos provenientes de MongoDB Atlas.
9. Abrir Feriados de Chile.
10. Verificar el consumo de Nager.Date.
11. Ejecutar una prueba unitaria.

---

# Ejecución con teléfono físico

Para utilizar un teléfono físico puede emplearse ADB Reverse:

```powershell
adb reverse tcp:8080 tcp:8080
```

También se incluye:

```text
CONECTAR_TELEFONO.bat
```

En ese escenario la URL del backend debe apuntar a:

```text
http://127.0.0.1:8080/
```

La configuración final destinada al examen con emulador utiliza `10.0.2.2`.

---

# APK Release firmado

El proyecto dispone de configuración para generar una versión Release firmada.

Ruta de salida:

```text
app/build/outputs/apk/release/app-release.apk
```

La firma utiliza un archivo `.jks`.

Las contraseñas privadas de firma no se publican en el repositorio.

La firma del APK fue verificada mediante `apksigner` y utiliza Android Signature Scheme v2.

> Antes de una entrega definitiva, el APK Release debe generarse nuevamente si hubo modificaciones posteriores en el código fuente, para asegurar que el binario corresponda exactamente a la última versión del proyecto.

---

# Usuarios de demostración

En una instalación limpia se encuentran disponibles las siguientes cuentas académicas:

## Supervisor Comercial

```text
supervisor@agencia.cl
12345
```

## Ejecutivo Comercial

```text
ejecutivo@agencia.cl
12345
```

## Gestión de Activaciones

```text
activaciones@agencia.cl
12345
```

## Marketing

```text
marketing@agencia.cl
12345
```

Estas cuentas se utilizan únicamente como datos de demostración académica.

La contraseña puede modificarse mediante la opción **¿Olvidaste tu contraseña?** de la pantalla de inicio de sesión.

---

# Recuperación de contraseña

Desde la pantalla de Login se encuentra disponible:

```text
¿Olvidaste tu contraseña?
```

El flujo permite:

1. ingresar el correo registrado;
2. ingresar una nueva contraseña;
3. confirmar la contraseña;
4. validar que la cuenta exista y esté activa;
5. guardar la nueva contraseña mediante Room;
6. volver al Login e iniciar sesión con la nueva clave.

---

# Mi perfil

Todos los perfiles pueden acceder a **Mi perfil** desde el menú lateral.

El usuario puede modificar:

- nombre;
- correo;
- área;
- contraseña.

El usuario no puede modificar desde esta pantalla:

- su rol;
- el estado activo/inactivo de su cuenta.

Estas operaciones permanecen bajo las reglas de administración correspondientes.

---

# GitHub

Repositorio del proyecto:

```text
https://github.com/luchovduoc/DSY1105
```

El desarrollo se realizó mediante control de versiones Git y GitHub.

El historial permite identificar cambios, integración de funcionalidades, correcciones y trabajo colaborativo.

---

# Trello

El equipo utilizó Trello para organizar:

- funcionalidades;
- desarrollo;
- pruebas;
- tareas pendientes;
- actividades terminadas;
- responsabilidades de los integrantes.

El tablero sirve como evidencia del proceso de planificación y trabajo colaborativo.

---

# Flujo de demostración recomendado

```text
1. Abrir Android Studio
2. Iniciar Spring Boot
3. Esperar Started BackendApplicationKt
4. Iniciar Pixel 8 API 34
5. Ejecutar la aplicación
6. Iniciar sesión
7. Mostrar permisos según perfil
8. Mostrar Mi perfil
9. Mostrar recuperación de contraseña si se solicita
10. Abrir catálogo remoto
11. Mostrar datos de MongoDB Atlas
12. Crear / editar / eliminar un evento según permisos
13. Abrir Feriados de Chile
14. Mostrar API externa Nager.Date
15. Mostrar recursos nativos
16. Mostrar una animación
17. Ejecutar EventoViewModelTest
18. Mostrar APK firmado
19. Mostrar GitHub y Trello
```

---

# Seguridad

El proyecto evita almacenar en el repositorio público:

- URI privada de MongoDB Atlas;
- credenciales privadas de base de datos;
- contraseñas del archivo JKS;
- información sensible de configuración.

Los valores privados se mantienen en archivos locales excluidos del control de versiones.

Las cuentas de demostración y sus claves simples existen exclusivamente para el contexto académico del proyecto.

---

# Estado final del proyecto

Proyecto preparado para la evaluación final de **DSY1105 – Desarrollo de Aplicaciones Móviles**.

Incluye:

- aplicación Android funcional;
- arquitectura MVVM;
- Material Design 3;
- cuatro perfiles diferenciados;
- login y registro;
- recuperación de contraseña;
- modificación de perfil;
- persistencia local Room;
- recursos nativos;
- animaciones funcionales;
- CRUD local;
- backend Spring Boot;
- MongoDB Atlas;
- CRUD remoto;
- API externa Nager.Date;
- Retrofit;
- pruebas UI y ViewModel;
- compatibilidad validada con Java 25;
- APK Release firmado;
- GitHub;
- Trello.
  """

out = Path("/mnt/data/README_FINAL_DSY1105.md")
out.write_text(readme, encoding="utf-8")
print(out)
