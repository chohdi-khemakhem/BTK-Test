FROM eclipse-temurin:17-jre

WORKDIR /app

COPY target/btk.war app.war

EXPOSE 8099

ENTRYPOINT ["java","-jar","/app/app.war"]