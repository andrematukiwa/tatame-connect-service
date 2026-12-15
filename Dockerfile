FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src ./src
RUN mvn -B clean package -DskipTests \
    && java -Djarmode=tools -jar target/tatame-connect-service.jar extract --destination target/extraido

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/extraido/lib ./lib
COPY --from=build /app/target/extraido/tatame-connect-service.jar app.jar

# Subida rapida no plano gratuito do Render, que tem muito pouca CPU:
# sobe a aplicacao uma vez durante o build, sem banco nem storage, so para gravar as classes
# ja processadas em app.jsa (CDS). Os valores abaixo sao ficticios e valem apenas neste passo.
# O java daqui precisa ser o mesmo do ENTRYPOINT, senao o app.jsa e ignorado.
RUN JWT_SECRET=somente-para-o-build-da-imagem-0123456789 \
    S3_ENDPOINT=http://localhost:1 S3_REGION=us-east-1 S3_ACCESS_KEY=build S3_SECRET_KEY=build \
    S3_PUBLIC_BASE_URL=http://localhost:1 \
    java -XX:ArchiveClassesAtExit=app.jsa -Dspring.context.exit=onRefresh \
      -Dspring.jpa.hibernate.ddl-auto=none -Dspring.flyway.enabled=false \
      -Dspring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect \
      -Dspring.jpa.properties.hibernate.boot.allow_jdbc_metadata_access=false \
      -jar app.jar \
    && test -s app.jsa

EXPOSE 8081
# TieredStopAtLevel=1: compilacao leve, gasta menos CPU na subida.
ENTRYPOINT ["java", "-XX:SharedArchiveFile=app.jsa", "-XX:TieredStopAtLevel=1", "-jar", "app.jar"]
