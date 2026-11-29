# Clínica Veterinaria — Aplicación web II

Aplicación web de gestión de **citas, mascotas e inventario** de una clínica veterinaria.
Continúa la propuesta de la Actividad 2 e implementa la tecnología back-end y front-end de la Actividad 4.

| Capa | Tecnologías |
|------|-------------|
| Back-end | **Java 17, Spring Boot 3**, Spring Data JPA (H2), JWT, BCrypt, **API REST documentada con Swagger (springdoc-openapi)** |
| Front-end | **React 18**, Vite, **Hooks** (`useState`, `useEffect`, `useContext`, `useReducer`), **Context API**, **Axios**, **React Router 6** |

## Ejecución local

Requisitos: JDK 17 o superior, Maven 3.9 y Node.js 18 o superior.

```bash
# Terminal 1 – back-end (http://localhost:4000)
cd backend
mvn spring-boot:run
# Swagger UI:  http://localhost:4000/swagger-ui.html
# Consola H2:  http://localhost:4000/h2-console  (JDBC URL: jdbc:h2:mem:veterinaria, usuario: sa)

# Terminal 2 – front-end (http://localhost:5173)
cd frontend
npm install
npm run dev
```

Usuarios de prueba: `admin@vet.com / admin123` y `vet@vet.com / vet123`.

Para probar la API en Swagger: ejecuta `POST /api/auth/login`, copia el `token`, pulsa **Authorize** y pégalo.

## Estructura

```
veterinaria-app/
├── backend/                       (Java 17 + Spring Boot)
│   ├── pom.xml · Dockerfile
│   └── src/main/
│       ├── resources/application.properties
│       └── java/com/clinica/veterinaria/
│           ├── controller/   (REST: Auth, Mascota, Cita, Inventario)
│           ├── service/      (reglas de negocio)
│           ├── repository/   (Spring Data JPA)
│           ├── model/        (entidades JPA)
│           ├── dto/          (datos de entrada y salida)
│           ├── security/     (JWT y filtro de autenticación)
│           ├── config/       (Swagger, CORS y datos de prueba)
│           └── exception/    (manejo de errores)
└── frontend/
    └── src/
        ├── api/client.js            (Axios + interceptores)
        ├── context/AuthContext.jsx  (Context API + useReducer)
        ├── components/              (Navbar, ProtectedRoute)
        └── pages/                   (Login, Inicio, Citas, Mascotas, Inventario)
```

## Despliegue

1. **Back-end** (Render, Railway u otro): directorio raíz `backend`, usando el `Dockerfile` incluido (o `mvn clean package` y `java -jar target/veterinaria-1.0.0.jar`). Variables: `JWT_SECRET` (32 caracteres o más) y `CORS_ORIGIN` (URL del front-end). El puerto se toma de la variable `PORT`.
2. **Front-end** (Netlify, Vercel u otro): directorio raíz `frontend`, comando `npm run build`, carpeta `dist`, variable `VITE_API_URL` (URL del back-end terminada en `/api`).

> La base de datos H2 vive en memoria para la demostración; en producción se cambia por MySQL o PostgreSQL en `application.properties`.
