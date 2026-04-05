FROM openjdk:17-jdk-alpine
WORKDIR /app

COPY target/school-jpa-0.0.1-SNAPSHOT.jar /app/school-jpa.jar

EXPOSE 8765

CMD ["java", "-jar", "school-jpa.jar"]