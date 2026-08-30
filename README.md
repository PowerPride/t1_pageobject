# t1_pageobject

на Windows

1)
```powershell
.\gradlew.bat clean allureReport
```

2)Пропиши в JAVA_HOME путь к JDK
```powershell
& "$env:JAVA_HOME\bin\jwebserver.exe" `
    -p 8081 `
    -d "$PWD\build\reports\allure-report\allureReport"
```

3) Открыть в браузере http://localhost:8081