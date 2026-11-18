Arquitectura del Proyecto: Cotización Ventas
Este documento describe la estructura de carpetas, el propósito de cada tipo de clase y el flujo general de la aplicación.

Estructura de Carpetas
La aplicación sigue una arquitectura por capas estándar de Spring Boot, ubicada en el paquete raíz com.mx.global.project.

1. controller
Propósito: Son los puntos de entrada de la API (Endpoint).
Función: Reciben las peticiones HTTP (GET, POST, PUT, DELETE), validan la entrada básica y delegan la lógica de negocio a los servicios.
Ejemplo: 
ArticuloController.java
 expone rutas como /api/articulos.
2. dto (Data Transfer Object)
Propósito: Objetos para el transporte de datos entre el cliente (frontend) y el servidor.
Función: Protegen la estructura interna de la base de datos (Entities) para no exponerla directamente al exterior. Permiten enviar solo la información necesaria.
Ejemplo: 
ArticuloDto.java
.
3. entity
Propósito: Representación de las tablas de la base de datos.
Función: Clases anotadas con JPA (@Entity) que mapean los campos de la clase con las columnas de las tablas.
Ejemplo: 
Articulo.java
.
4. mapper
Propósito: Conversión de objetos.
Función: Contienen la lógica para transformar una Entity en un DTO (para enviar al cliente) y viceversa (para guardar en la base de datos).
Ejemplo: 
ArticuloMapper.java
.
5. repository
Propósito: Acceso a datos.
Función: Interfaces que extienden de JpaRepository. Permiten realizar operaciones CRUD (Crear, Leer, Actualizar, Borrar) en la base de datos sin escribir SQL manualmente.
6. service
Propósito: Lógica de negocio.
Función: Aquí se define "qué hace" la aplicación. Se divide usualmente en una Interfaz (ej. ArticuloService) y una Implementación (ej. ArticuloServiceImpl). Coordina entre repositorios y mappers.
7. security
Propósito: Seguridad y autenticación.
Función: Configura el acceso a las rutas, manejo de usuarios, JWT (si aplica) y permisos.
Flujo del Programa
El flujo típico de una petición (por ejemplo, obtener un artículo) es el siguiente:

Request: El cliente envía una petición GET a /api/articulos/{id}.
Controller: 
ArticuloController
 recibe la petición y llama al método correspondiente en ArticuloService.
Service: ArticuloServiceImpl recibe la llamada.
Usa el ArticuloRepository para buscar la Entity en la base de datos.
Si la encuentra, usa ArticuloMapper para convertir la Entity (datos crudos de DB) a un ArticuloDto (datos listos para el cliente).
Response: El 
Controller
 recibe el DTO y lo devuelve al cliente con un código de estado HTTP (ej. 200 OK).
Resumen de Clases Principales
Tipo	Responsabilidad
Controller	Maneja la comunicación HTTP.
Service	Implementa las reglas de negocio.
Repository	Realiza las consultas a la base de datos.
Entity	Representa la tabla en la base de datos.
DTO	Formato de datos para el exterior.
Mapper	Traduce entre Entity y DTO.

## Ejecutar frontend, backend y Firebird con Docker

La composicion `compose.yaml` de la raiz del repositorio levanta el frontend, el backend Spring Boot y Firebird. El frontend queda disponible en `http://localhost:3000`; el backend tambien se publica en `http://localhost:8080`.

Requisitos:

- Docker Desktop con Docker Compose.
- El repositorio del frontend clonado como carpeta hermana en `../sprint_cotiza`.
- El respaldo Firebird `.fbk` disponible en el host.

Desde la raiz de `CotizacionVentas`, crea el archivo `.env` a partir de `.env.example`. Confirma que `FIREBIRD_BACKUP_PATH` apunte al archivo `.fbk` y cambia `FIREBIRD_ROOT_PASSWORD` por una contrasena propia. La misma contrasena se usa para la instancia Firebird y la conexion del backend. El valor inicial de `FIREBIRD_IMAGE` es Firebird 3.0.13; si conoces la version de Firebird usada para crear el respaldo, ajusta la imagen a una version compatible.

```powershell
Copy-Item .env.example .env
docker compose up --build -d
docker compose logs -f
```

En el primer inicio, `restore-database` restaura `SAE90Empre01.fbk` como `SAE90Empre01.fdb` dentro del volumen persistente `firebird-data`. En inicios posteriores omite la restauracion si la base ya existe. Para revisar el estado usa `docker compose ps`; para detener los servicios ejecuta `docker compose down`.

El volumen conserva la base restaurada aunque se eliminen los contenedores. No ejecutes `docker compose down -v` salvo que quieras eliminar tambien la base de datos del volumen y restaurarla de nuevo desde el respaldo.