#!/bin/bash

# Startup script for Spring Boot backend on Opalstack
# Place this in your app directory: ~/apps/your-backend-app/

cd "$(dirname "$0")"

# Set Java home if needed (Opalstack typically has Java 17 available)
# export JAVA_HOME=/usr/lib/jvm/java-17-openjdk

# Set production profile
export SPRING_PROFILES_ACTIVE=production

# JVM options for production
JVM_OPTS="-Xms256m -Xmx512m -XX:+UseG1GC"

# Start the application
java $JVM_OPTS -jar jobportal-backend-1.0.0.jar

# If you want to run in background and log output:
# nohup java $JVM_OPTS -jar jobportal-backend-1.0.0.jar > app.log 2>&1 &
# echo $! > app.pid


