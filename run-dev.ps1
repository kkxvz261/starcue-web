## .\run-dev.ps1 : 환경변수 입력 및 Spring Boot 애플리케이션 실행

Get-Content .env | ForEach-Object {
  if ($_ -match '^\s*([^#][^=]+)=(.*)$') {
    [Environment]::SetEnvironmentVariable($matches[1].Trim(), $matches[2].Trim(), "Process")
  }
}

.\mvnw.cmd spring-boot:run