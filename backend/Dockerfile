# Build Stage
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# 1. Copy config files first
COPY settings.xml .
COPY pom.xml .

# 2. Download dependencies (This layer will be cached unless pom.xml changs)
RUN mvn -s settings.xml dependency:go-offline -B

# 3. Copy source and build
COPY src ./src
RUN mvn -s settings.xml package -DskipTests

# Run Stage
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
