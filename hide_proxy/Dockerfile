# =============================================================
# Multi-stage Dockerfile for Hide Proxy Spring Boot application
# =============================================================

# ---- Stage 1: Build ----
# Use a Maven image that includes JDK 21 to compile the project
FROM maven:3.9-amazoncorretto-21 AS build

# Set the working directory inside the container
WORKDIR /app

# Copy only the pom.xml first to leverage Docker layer caching.
# Dependencies are downloaded once and reused on subsequent builds
# as long as pom.xml hasn't changed.
COPY pom.xml .
RUN mvn dependency:go-offline -q

# Copy the source code and compile it into a jar.
# -DskipTests skips running tests during the build.
COPY src ./src
RUN mvn package -DskipTests -q

# ---- Stage 2: Run ----
# Use a lightweight JRE-only image — no Maven or JDK needed at runtime.
# This keeps the final image small and free of unnecessary build tools.
FROM amazoncorretto:21-alpine

# Set the working directory for the application
WORKDIR /app

# Copy only the compiled jar from the build stage.
# Everything else (source code, Maven, dependencies) is left behind.
COPY --from=build /app/target/*.jar app.jar

# Inform Docker that the app listens on port 8081
EXPOSE 8081

# Start the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
