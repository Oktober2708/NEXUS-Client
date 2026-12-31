@echo off
call gradlew.bat build
if errorlevel 1 (
  echo.
  echo Build failed. Copy the error text and send it to ChatGPT.
  pause
  exit /b 1
)
echo.
echo Build complete: build\libs\nexus-0.1.0.jar
pause
