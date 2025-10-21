# Spring Boot + Render con perfiles (`local` y `render`)

Este ejemplo define dos perfiles:
- **local** (por defecto en tu máquina): fuerza `server.port=8080`.
- **render** (en Render/Docker): usa `server.port=${PORT:8080}`.

## Cómo correr en local
```bash
# Compilar
mvn -DskipTests package

# Ejecutar con perfil por defecto (local)
java -jar target/spring-boot-render-profiles-0.0.1-SNAPSHOT.jar
# o explícito
java -Dspring.profiles.active=local -jar target/spring-boot-render-profiles-0.0.1-SNAPSHOT.jar

# También puedes usar:
mvn spring-boot:run -Dspring-boot.run.profiles=local
```
Abre: `http://localhost:8080/`

## Cambiar de perfil en local
```bash
# render en local (simulando Render)
java -Dspring.profiles.active=render -DPORT=9090 -jar target/spring-boot-render-profiles-0.0.1-SNAPSHOT.jar
# Abre: http://localhost:9090/
```

## Despliegue en Render
### Con Dockerfile (recomendado)
El `Dockerfile` ya exporta `SPRING_PROFILES_ACTIVE=render`. Pasos:
1. Sube el repo a GitHub/GitLab.
2. En Render → **New +** → **Web Service** → conecta el repo.
3. Render detectará el `Dockerfile`. Sin comandos extra.
4. La app escuchará en el puerto que Render indique en `PORT`.

### Sin Docker
- **Build Command:** `./mvnw -DskipTests package` (o `mvn -DskipTests package`)
- **Start Command:** `java -jar target/spring-boot-render-profiles-0.0.1-SNAPSHOT.jar`
- **Environment Variables:** `SPRING_PROFILES_ACTIVE=render`

## Endpoints
- `GET /` → JSON de bienvenida e incluye el `profile` activo.
- `GET /actuator/health` → Health check
