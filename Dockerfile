# -------- Stage 1: Build the project --------
FROM eclipse-temurin:21-jdk-alpine as builder

WORKDIR /app

# Copy entire source code (including pom.xml)
COPY . .

# Build the project (maven wrapper or system mvn)
RUN ./mvnw clean package -DskipTests

# -------- Stage 2: Run the app --------
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Copy built JAR from builder stage
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
