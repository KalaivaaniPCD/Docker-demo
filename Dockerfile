FROM openjdk:17.0.2-jdk
EXPOSE 8085
ADD target/Docker-demo-0.0.1-SNAPSHOT.jar Docker-demo-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java","-jar","Docker-demo-0.0.1-SNAPSHOT.jar"]