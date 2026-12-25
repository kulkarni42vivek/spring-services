FROM eclipse-temurin

WORKDIR /app

COPY target/product-service-1.0.0.jar product-service.jar

EXPOSE 50431

ENTRYPOINT [ "java","-jar","product-service.jar" ]