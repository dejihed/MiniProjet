#Start with a base image containing Java runtime
FROM eclipse-temurin:17-jdk

#Information around who maintains the image
LABEL "org.opencontainers.image.authors"="jihed.com"

# Add the application's jar to the image
COPY target/car-microservice-0.0.1-SNAPSHOT.jar car-microservice-0.0.1-SNAPSHOT.jar


# execute the application
ENTRYPOINT ["java", "-jar", "car-microservice-0.0.1-SNAPSHOT.jar"]