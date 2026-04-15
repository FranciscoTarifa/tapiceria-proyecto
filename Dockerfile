# Etapa 1: Construcción (Build)
FROM maven:3.9.6-eclipse-temurin-21-alpine AS build
WORKDIR /app

# Copiamos primero el archivo pom para descargar dependencias (Cache)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiamos el código fuente y compilamos
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: Ejecución (Run)
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copiamos el archivo compilado desde la Etapa 1
COPY --from=build /app/target/tapiceria-1.0.0.jar app.jar

# Variables de entorno que deben inyectarse en el Host (Se configuran en Render/Railway)
ENV PORT=8080
ENV SPRING_DATASOURCE_URL=${SPRING_DATASOURCE_URL}
ENV SPRING_DATASOURCE_USERNAME=${SPRING_DATASOURCE_USERNAME}
ENV SPRING_DATASOURCE_PASSWORD=${SPRING_DATASOURCE_PASSWORD}

EXPOSE 8080

ENTRYPOINT ["java", "-Xmx384m", "-Xms384m", "-jar", "app.jar"]
