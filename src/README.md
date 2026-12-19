Objectifs:
- Configurer et Tester un projet Spring Boot avec starters
Prerequis:
- Installer le JDK 21 (17 au minimum), 
- Maven (ou Gradle) 
- IntelliJ IDEA. 
- Réviser la programmation orientée objet en Java (interfaces, classes abstraites, collections). 
- Vérifier avec java -version et mvn -v.
Commandes de lancement:
  mvn spring-boot:run   # Démarre l'application depuis Maven
  mvn spring-boot:run -Dspring-boot.run.profiles=dev  # Idem, avec un profil explicite
  mvn clean package puis java -jar target/academie-api.jar  # Construit puis lance le JAR exécutable
  java -jar academie-api.jar --server.port=9090  # Surcharge une propriété
URL de test:
-  http://localhost:8080/api/ping
- http://localhost:8080/actuator/health

Fusionnez develop dans main, posez le tag td1 et poussez :
- git tag td1 
- git push origin main develop --tags

Pour TD2:
Lien swagger: http://localhost:8080/swagger-ui.html
Lien OpenApi: http://localhost:8080/v3/api-docs
