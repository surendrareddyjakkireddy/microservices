FROM openjdk:17-jdk-alpine
WORKDIR /app

COPY target/school-eureka-service-0.0.1-SNAPSHOT.jar /app/school-eureka-service.jar

EXPOSE 8765

CMD ["java", "-jar", "school-eureka-service.jar"]