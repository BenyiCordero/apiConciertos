# API de Conciertos

API REST desarrollada con Spring Boot 4, Java 21 y MongoDB Atlas para administrar la colección `conciertos` de la base de datos `ConciertosDB`.

## Requisitos

- Java 21
- Maven (o `mvnw.cmd` incluido)
- MongoDB Atlas

## Configuración

Configura la variable de entorno `MONGODB_URI` con la cadena de conexión de MongoDB Atlas. No escribas la contraseña directamente en el código fuente.

En Windows PowerShell:

```powershell
$env:MONGODB_URI = "mongodb+srv://usuario:password@cluster.mongodb.net/"
```

Ejecuta la aplicación:

```powershell
./mvnw.cmd spring-boot:run
```

La API estará disponible en `http://localhost:8080`.

Al iniciar, se insertan los 10 conciertos iniciales únicamente si la colección está vacía. Si la colección ya contiene registros, no se duplican.

## Endpoints

### Consulta general

```http
GET /api/v1/conciertos
```

### Consulta filtrada

Los filtros se pueden combinar:

```http
GET /api/v1/conciertos?ciudad=CDMX
GET /api/v1/conciertos?artista=Coldplay
GET /api/v1/conciertos?precioMaximo=2000
GET /api/v1/conciertos?ciudad=Monterrey&precioMaximo=2000
```

### Consulta por ID

```http
GET /api/v1/conciertos/{id}
```

### Crear

```http
POST /api/v1/conciertos
Content-Type: application/json
```

```json
{
  "nombre": "Noche de Jazz",
  "artista": "Norah Jones",
  "fecha": "2027-07-10",
  "lugar": "Auditorio Nacional",
  "ciudad": "CDMX",
  "precio": 1600,
  "boletosDisponibles": 2500
}
```

### Actualizar

```http
PUT /api/v1/conciertos/{id}
Content-Type: application/json
```

Utiliza el mismo formato JSON del registro.

### Eliminar

```http
DELETE /api/v1/conciertos/{id}
```

## Respuestas HTTP

- `200 OK`: consulta o actualización exitosa.
- `201 Created`: registro creado.
- `204 No Content`: registro eliminado.
- `400 Bad Request`: datos inválidos.
- `404 Not Found`: concierto inexistente.
- `500 Internal Server Error`: error inesperado.

## Compilación

```powershell
./mvnw.cmd -DskipTests package
```
