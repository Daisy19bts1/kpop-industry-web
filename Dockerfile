# Etapa 1: compilar el proyecto con Maven
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: ejecutar el .jar ya compilado con una imagen liviana de Java
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/kpop-industry-web.jar app.jar

EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
