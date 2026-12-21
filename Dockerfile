# ==========================================
# STAGE 1: BUILD
# ==========================================
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

# First, we copy the dependencies
COPY pom.xml .

# Download the Maven dependencies
RUN mvn dependency:go-offline

# We copy the source code
COPY src ./src

# We build the project
RUN mvn clean package -DskipTests

# ==========================================
# STAGE 2: RUNTIME
# ==========================================
FROM eclipse-temurin:17-jre

WORKDIR /app

# We copy only the generated JAR
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]