# API de Conciertos

Proyecto compuesto por:

- `concierto`: API REST con Spring Boot, Java 21 y MongoDB Atlas.
- `front`: frontend web opcional.
- `conciertos`: aplicación Android que consume la API pública.

## Backend

Configura la variable de entorno `MONGODB_URI` antes de ejecutar Spring Boot.

```powershell
$env:MONGODB_URI = "mongodb+srv://USUARIO:CONTRASENA@CLUSTER.mongodb.net/"
cd concierto
./mvnw.cmd spring-boot:run
```

El backend escucha en el puerto `8070` y expone:

```text
GET    /api/v1/conciertos
GET    /api/v1/conciertos/{id}
POST   /api/v1/conciertos
PUT    /api/v1/conciertos/{id}
DELETE /api/v1/conciertos/{id}
```

## Android

La aplicación utiliza la API pública configurada en `ApiClient.kt`:

```text
http://api.smarttech.icu/
```

## Nginx

```nginx
server {
    listen 80;
    server_name api.smarttech.icu;

    location /api/v1/ {
        proxy_pass http://localhost:8070;
        proxy_http_version 1.1;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```
