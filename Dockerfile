# Stage 1: Build con Gradle
FROM gradle:8.11-jdk21 as builder
WORKDIR /app
COPY . .
RUN gradle bootJar --no-daemon

# Stage 2: Runtime con OpenJDF
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=builder /app/build/libs/discografia-1.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]