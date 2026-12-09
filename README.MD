Используемый стек:
    java 21
    maven
    selenium
    cucumber
    junit5
    allure
    owner
    jackson
    google chrome
    chromedriver(selenium manager подтягивает драйвер)

Тесты запускаются через команду mvn clean test

Алюр отчёт формируется через команду mvn allure:report в папку \sberAuth\target\site\allure-maven-plugin
Поднять алюр серв для отчёта mvn allure:serve

Описание проекта:
Пакет config -
DriverManager отвечает за экземпляр браузера и его параметры запуска - настроено игнорирование сертификатов
TestsProperties, Properties - для чтения конфига из файла пропертиз

Хуки отвечают за открытие, закрытие браузера

пакет page - Используется Page object патерн с локаторами @FindBy
пакет tests:
Steps - связывает фича шаги с методами страниц.
CucumberRunner - точка входа, подключение алюр плагина и отчёта.