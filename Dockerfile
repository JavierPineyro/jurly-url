# Usa la imagen base de OpenJDK para Java 21
FROM openjdk:21-jdk-slim

# Establece el directorio de trabajo en el contenedor
WORKDIR /app

# Copia el archivo JAR generado por la build de Spring Boot
COPY target/jurly-0.0.1-SNAPSHOT.jar app.jar

# Copia la carpeta "data" para SQLite
COPY data/ ./data/

# Expone el puerto que usará la aplicación
EXPOSE 8080

# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]
