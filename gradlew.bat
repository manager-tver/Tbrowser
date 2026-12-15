@echo off
setlocal
set APP_HOME=%~dp0
if defined JAVA_HOME (
  set JAVACMD=%JAVA_HOME%\bin\java.exe
) else (
  set JAVACMD=java.exe
)
where %JAVACMD% >nul 2>nul
if errorlevel 1 (
  echo ERROR: Java was not found. Install JDK 17 and set JAVA_HOME.
  exit /b 1
)
"%JAVACMD%" -classpath "%APP_HOME%gradle\wrapper\gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain %*
