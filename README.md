# t1_pageobject

на Windows

1) Запустить все тесты
```powershell
.\gradlew.bat :api-tests:test :ui-tests:test
```

2) Запустить API smoke
```powershell
.\gradlew.bat :api-tests:smoke
```

3) Запустить UI smoke
```powershell
.\gradlew.bat :ui-tests:smoke
```

4) Собрать Allure-отчёт UI тестов
```powershell
.\gradlew.bat :ui-tests:test :ui-tests:allureReport
```

5) Пропиши в JAVA_HOME путь к JDK
```powershell
& "$env:JAVA_HOME\bin\jwebserver.exe" `
    -p 8081 `
    -d "$PWD\ui-tests\build\reports\allure-report\allureReport"
```

6) Открыть в браузере http://localhost:8081