$project = "C:\Projects\flowguard"

Start-Process powershell -ArgumentList "-NoExit", "-Command", "
cd '$project'
`$env:SERVER_PORT='8080'
`$env:SERVER_INSTANCE='Instance-1'
.\mvnw spring-boot:run
"

Start-Process powershell -ArgumentList "-NoExit", "-Command", "
cd '$project'
`$env:SERVER_PORT='8081'
`$env:SERVER_INSTANCE='Instance-2'
.\mvnw spring-boot:run
"

Start-Process powershell -ArgumentList "-NoExit", "-Command", "
cd '$project'
`$env:SERVER_PORT='8082'
`$env:SERVER_INSTANCE='Instance-3'
.\mvnw spring-boot:run
"