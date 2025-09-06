# --- Стадия сборки ---
FROM maven:3.9.9-eclipse-temurin-24 AS builder
WORKDIR /opt/app
COPY mvnw pom.xml ./
COPY ./src ./src
RUN mvn clean package -DskipTests

# --- Стадия запуска ---
FROM eclipse-temurin:24-jre
WORKDIR /opt/app
EXPOSE 8080
COPY --from=builder /opt/app/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
