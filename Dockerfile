FROM eclipse-temurin:21-jre-ubi10-minimal

RUN microdnf install -y curl-minimal \
    && microdnf clean all

WORKDIR /app
COPY target/*.jar /app/app.jar
RUN chown -R 1001:1001 /app

USER 1001:1001
EXPOSE 9080

HEALTHCHECK --interval=1m --timeout=10s --start-period=30s --retries=3 \
    CMD curl -f -s -o /dev/null http://localhost:9080/actuator/health || exit 1

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
