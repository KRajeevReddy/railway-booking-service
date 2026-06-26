# --- Stage 1: Build Workspace ---
FROM maven:3.9.6-eclipse-temurin-21-alpine AS builder
WORKDIR /workspace
# Copy the pom.xml and source code into the build image
COPY pom.xml .
COPY src ./src
# Compile and package the Spring Boot JAR file without running tests
RUN mvn clean package -DskipTests

# --- Stage 2: Runtime Execution Container ---
FROM eclipse-temurin:21-jre-alpine
WORKDIR /opt/app
# Copy the compiled JAR file from the builder stage
COPY --from=builder /workspace/target/*.jar app.jar
# Use a non-root user for security compliance inside Kubernetes
USER 1000:1000
ENTRYPOINT ["java", "-jar", "app.jar"]
