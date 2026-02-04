# Etapa 1: Build
FROM gradle:8.14.3-jdk21 AS build

WORKDIR /app
COPY . .

# Dar permisos al wrapper
RUN chmod +x ./gradlew

# Usar EL WRAPPER del proyecto
RUN ./gradlew bootJar --no-daemon

# Etapa 2: Runtime
FROM eclipse-temurin:21-jdk

WORKDIR /app
COPY --from=build /app/build/libs/*.jar platzi_market.jar

EXPOSE 9091
ENTRYPOINT ["java", "-Dspring.profiles.active=pdn", "-jar", "platzi_market.jar"]