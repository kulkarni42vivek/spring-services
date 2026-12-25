FROM eclipse-temurin

WORKDIR /app

COPY target/kafka-producer-service-one-1.0.0.jar kafka-producer-one-service.jar

EXPOSE 56566

ENTRYPOINT [ "java","-jar","kafka-producer-one-service.jar" ]