# Stage 1: Build
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Сначала копируем только конфиг и качаем зависимости (этот слой закэшируется)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Теперь копируем код и собираем
COPY src ./src
RUN mvn package -DskipTests

# Stage 2: Run
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]