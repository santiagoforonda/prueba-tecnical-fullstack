FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /app
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src ./src
RUN mvn -B clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /app
ENV TZ=America/Bogota
RUN groupadd --system spring && useradd --system --gid spring spring
USER spring:spring
COPY --from=builder /app/target/inventory-api-1.0.0-SNAPSHOT.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-Duser.timezone=America/Bogota", "-jar", "app.jar"]