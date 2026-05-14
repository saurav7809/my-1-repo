# =========================
# 1) Build stage (Maven)
# =========================
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app

# Copy pom.xml first for dependency caching
COPY pom.xml .
RUN mvn -q -B dependency:go-offline

# Copy source and build the jar
COPY src ./src
RUN mvn -q -B clean package -DskipTests

# =========================
# 2) Runtime stage (JRE)
# =========================
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app

# Create non-root user (recommended best practice)
RUN useradd -ms /bin/bash spring
USER spring

# Copy the built jar from builder stage
COPY --from=builder /app/target/*.jar app.jar

# Expose the app port
EXPOSE 8080

# Run the Spring Boot app
ENTRYPOINT ["java","-jar","app.jar"]