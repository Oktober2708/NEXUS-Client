@echo off
setlocal
set "GRADLE_VERSION=9.5.1"
set "GRADLE_HOME=%USERPROFILE%\.gradle\nexus-bootstrap\gradle-%GRADLE_VERSION%"
set "GRADLE_EXE=%GRADLE_HOME%\bin\gradle.bat"

if not exist "%GRADLE_EXE%" (
  echo Downloading Gradle %GRADLE_VERSION%...
  powershell -NoProfile -ExecutionPolicy Bypass -Command ^
    "$ErrorActionPreference='Stop'; $base=Join-Path $env:USERPROFILE '.gradle\nexus-bootstrap'; New-Item -ItemType Directory -Force -Path $base | Out-Null; $zip=Join-Path $base 'gradle.zip'; Invoke-WebRequest 'https://services.gradle.org/distributions/gradle-9.5.1-bin.zip' -OutFile $zip; Expand-Archive -Force $zip $base; Remove-Item $zip"
  if errorlevel 1 (
    echo Gradle download failed. Check your internet connection.
    exit /b 1
  )
)
call "%GRADLE_EXE%" %*
endlocal
