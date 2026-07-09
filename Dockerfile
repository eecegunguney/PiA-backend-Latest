# --- Build stage ---
FROM eclipse-temurin:25-jdk AS build
WORKDIR /app

# Maven wrapper + pom.xml önce kopyalanır (bağımlılık cache'i için)
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw dependency:go-offline -B

# Kaynak kod kopyalanır ve derlenir
COPY src ./src
RUN ./mvnw clean package -DskipTests -B

# --- Runtime stage ---
FROM eclipse-temurin:25-jre
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

# Render PORT env değişkenini application.yaml (server.port: ${PORT:8080}) okuyor
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
