FROM public-docker.bithumb.com/amazoncorretto:21.0.7 AS builder

COPY . /data
WORKDIR /data
RUN ./gradlew buildFatJar --no-daemon

FROM public-docker.bithumb.com/docker:28.1.1-cli

COPY --from=builder /data/build/libs/node-data-importer-all.jar /app/node-data-importer.jar

RUN adduser node_builder -u 1000 -D
WORKDIR /app
USER root
RUN sed -i 's/https\:\/\//http\:\/\//g' /etc/apk/repositories && apk update && apk add openjdk21

USER node_builder
CMD ["java", \
    "-server", \
    "-XX:+UnlockExperimentalVMOptions", \
    "-XX:InitialRAMPercentage=50.0", \
    "-XX:MinRAMPercentage=50.0", \
    "-XX:MaxRAMPercentage=50.0", \
    "-XX:MaxGCPauseMillis=100", \
    "-XX:+UseStringDeduplication", \
    "-jar", \
    "node-data-importer.jar"]
