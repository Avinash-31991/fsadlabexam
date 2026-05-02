@echo off
setlocal
set MVNW_HOME=%~dp0
if not exist "%MVNW_HOME%\.mvn\wrapper\maven-wrapper.jar" (
  echo Maven Wrapper JAR not found in %MVNW_HOME%\.mvn\wrapper\maven-wrapper.jar
  exit /b 1
)
java -cp "%MVNW_HOME%\.mvn\wrapper\maven-wrapper.jar" -Dmaven.multiModuleProjectDirectory="%MVNW_HOME%" org.apache.maven.wrapper.MavenWrapperMain %*
