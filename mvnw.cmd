@ECHO OFF
SETLOCAL

SET "MAVEN_PROJECTBASEDIR=%~dp0"
IF "%MAVEN_PROJECTBASEDIR:~-1%"=="\" SET "MAVEN_PROJECTBASEDIR=%MAVEN_PROJECTBASEDIR:~0,-1%"

SET "WRAPPER_DIST_DIR=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\dist"
SET "MVN_HOME=%WRAPPER_DIST_DIR%\apache-maven-3.9.9"
SET "ZIP_PATH=%WRAPPER_DIST_DIR%\maven.zip"

IF NOT EXIST "%MVN_HOME%\bin\mvn.cmd" (
  IF NOT EXIST "%WRAPPER_DIST_DIR%" MKDIR "%WRAPPER_DIST_DIR%"
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference = 'SilentlyContinue'; Invoke-WebRequest -UseBasicParsing -Uri 'https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.9/apache-maven-3.9.9-bin.zip' -OutFile '%ZIP_PATH%'; Expand-Archive -Path '%ZIP_PATH%' -DestinationPath '%WRAPPER_DIST_DIR%' -Force"
  IF ERRORLEVEL 1 (
    ECHO Failed to download or extract Maven 3.9.9.
    EXIT /B 1
  )
)

CALL "%MVN_HOME%\bin\mvn.cmd" %*
EXIT /B %ERRORLEVEL%