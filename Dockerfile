FROM eclipse-temurin:21-jdk
EXPOSE 8080
ADD target/springboot-k8s-secret-configmap.jar springboot-k8s-secret-configmap.jar
ENTRYPOINT ["java","-jar","springboot-k8s-secret-configmap.jar"]