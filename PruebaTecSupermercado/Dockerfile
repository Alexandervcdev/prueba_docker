FROM eclipse-temurin:17-jre
ARG JAR_FILE=target/PruebaTecSupermercado-0.0.1.jar
COPY ${JAR_FILE} appSupermercado.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "appSupermercado.jar"]
LABEL authors="ALEX"
