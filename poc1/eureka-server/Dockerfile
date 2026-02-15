FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY target/*.jar app.jar

EXPOSE 8761

HEALTHCHECK --interval=10s --timeout=5s --retries=10 \
  CMD curl -f http://localhost:8761/actuator/health || exit 1

ENTRYPOINT ["java","-jar","app.jar"]