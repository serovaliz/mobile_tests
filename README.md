# UI-автотесты для мобильного приложения Wikipedia (Appium)

Мобильные UI-тесты для Android-приложения Wikipedia (Alpha-версия) с применением паттерна Page Object (опционально) и фреймворка Selenide (в связке с Appium).

## Стек

<p align="center">
<img width="6%" title="IntelliJ IDEA" src="media/logo/Intelij_IDEA.svg">
<img width="6%" title="Java" src="media/logo/Java.svg">
<img width="6%" title="Selenide" src="media/logo/Selenide.svg">
<img width="6%" title="Appium" src="media/logo/Appium.svg">
<img width="6%" title="Allure Report" src="media/logo/Allure_Report.svg">
<img width="6%" title="Gradle" src="media/logo/Gradle.svg">
<img width="6%" title="JUnit5" src="media/logo/JUnit5.svg">
</p>

## Сценарии

| Тест | Проверка |
| --- | --- |
| `successfulSearchTest` | Переход во вкладку поиска, ввод запроса "Appium" и проверка наличия непустой выдачи |
| `successfulOnboardingScreenSearchTest` | Прохождение всех экранов онбординга (свайпы/клики по "Forward"), пропуск обучения ("Skip") и успешный поиск статьи "Appium" |


## <img width="4%" style="vertical-align:middle" title="Allure-Report" src="media/logo/Allure_Report.svg"> Пример Allure-Report

<p align="center">
<img title="Allure-отчёт" src="media/screens/Allure.png">
</p>

## Пример локального запуска

<p align="center">
<img title="Локальный запуск" src="media/screens/Анимация.gif">
</p>
