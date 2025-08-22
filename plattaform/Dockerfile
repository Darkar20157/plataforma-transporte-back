# Etapa de construcción - Usar imagen específica con JDK 21
FROM eclipse-temurin:21-jdk-alpine AS build

# Instalar Maven
RUN apk add --no-cache maven

# Directorio de trabajo
WORKDIR /app

# Copiar configuración de Maven
COPY pom.xml .

# Descargar dependencias
RUN mvn dependency:go-offline -B

# Copiar código fuente
COPY src ./src

# Compilar aplicación
RUN mvn clean package -DskipTests -B

# Etapa de ejecución - Solo JRE 21
FROM eclipse-temurin:21-jre-alpine

# Instalar dumb-init para manejo de señales
RUN apk add --no-cache dumb-init

# Crear usuario no-root
RUN addgroup -g 1001 -S spring && \
    adduser -u 1001 -S spring -G spring

# Directorio de trabajo
WORKDIR /app

# Copiar JAR desde etapa de construcción
COPY --from=build /app/target/*.jar app.jar

# Cambiar propietario
RUN chown spring:spring app.jar

# Usuario no-root
USER spring:spring

# Puerto
EXPOSE 8080

# Comando de ejecución con dumb-init
ENTRYPOINT ["dumb-init", "--"]
CMD ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-Dserver.port=${PORT:-8080}", "-jar", "app.jar"]