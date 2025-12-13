# Автоматизированные тесты для Wikipedia

Проект автоматизированного тестирования веб-версии и Android-приложения Wikipedia, созданный в рамках финального задания курса по автоматизации тестирования.

## Описание проекта

Проект содержит комплексные автоматизированные тесты для проверки функциональности сайта Wikipedia и его мобильного приложения. Реализованы сценарии тестирования основных пользовательских сценариев: навигация, поиск, отображение контента.

## Реализованные возможности

- **Веб-тесты**: 10 стабильных сценариев для тестирования сайта Wikipedia
- **Мобильные тесты**: 7 сценариев для тестирования Android-приложения
- **Page Object Model**: Архитектурный паттерн для организации кода тестов
- **Параметризация тестов**: Использование TestNG DataProvider
- **Явные ожидания**: WebDriverWait для стабильности тестов
- **Конфигурация**: Гибкие настройки через config.properties

## Технологический стек

- **Язык**: Java 17
- **Сборка**: Maven 3.9.11
- **Веб-тестирование**: Selenium WebDriver 4.27.0, TestNG 7.8.0
- **Мобильное тестирование**: Appium Java Client 9.3.0
- **Управление драйверами**: WebDriverManager 5.9.2
- **IDE**: IntelliJ IDEA / Eclipse / NetBeans

## Структура проекта

```
src/test/java/
├── pages/
│   ├── web/                    # Page Object классы для веб-страниц
│   │   ├── WikipediaArticlePage.java
│   │   ├── WikipediaMainPage.java
│   │   └── WikipediaSearchResultsPage.java
│   └── mobile/                 # Page Object классы для мобильных экранов
│       ├── WikipediaMobileArticleScreen.java
│       ├── WikipediaMobileMainScreen.java
│       └── WikipediaMobileSearchScreen.java
├── tests/
│   ├── web/                    # Классы веб-тестов
│   │   ├── WikipediaArticleTest.java
│   │   ├── WikipediaMainPageTest.java
│   │   └── WikipediaSearchTest.java
│   └── mobile/                 # Классы мобильных тестов
│       └── WikipediaMobileTests.java
└── utils/                      # Утилитарные классы
    ├── ConfigReader.java       # Чтение конфигурации
    └── WaitUtils.java          # Вспомогательные методы ожидания

src/test/resources/
├── config.properties           # Конфигурационные параметры
├── testng-web.xml             # Конфигурация запуска веб-тестов
├── testng-mobile.xml          # Конфигурация запуска мобильных тестов
└── testng-all.xml             # Конфигурация запуска всех тестов
```

## Требования к окружению

### Для веб-тестов:
- JDK 11 или выше
- Maven 3.6+
- Браузер Chrome/Firefox/Edge
- WebDriver загружается автоматически через WebDriverManager

### Для мобильных тестов:
- JDK 11 или выше
- Maven 3.6+
- Node.js и npm
- Appium Server 2.x
- Android Studio с установленным Android SDK
- Android эмулятор с API 30 (Android 11) или выше
- Приложение Wikipedia установлено на эмуляторе

## Установка и настройка

### 1. Клонирование репозитория

```bash
git clone https://github.com/username/TestingFinalProject.git
cd TestingFinalProject
```

### 2. Установка зависимостей

Выполняется команда:
```cmd
mvn clean install "-DskipTests"
```

### 3. Настройка конфигурации (опционально)

При необходимости параметры настраиваются в файле `src/test/resources/config.properties`:

```properties
# Веб-тесты
web.base.url=https://ru.wikipedia.org
web.browser=chrome
web.implicit.wait=10

# Мобильные тесты
mobile.appium.server.url=http://127.0.0.1:4723
mobile.device.name=emulator-5554
mobile.platform.version=11.0
mobile.app.package=org.wikipedia
mobile.app.activity=org.wikipedia.main.MainActivity
mobile.implicit.wait=10
mobile.explicit.wait=15
```

### 4. Настройка для мобильных тестов

Для мобильных тестов требуется установить переменную окружения ANDROID_HOME:

```cmd
setx ANDROID_HOME "C:\Users\<User>\AppData\Local\Android\Sdk"
setx PATH "%PATH%;%ANDROID_HOME%\platform-tools"
```

Или используется скрипт `setup-android-home.bat`.

## Запуск тестов

**Важно для PowerShell**: Параметры Maven с `-D` заключаются в кавычки: `"-Dtest=..."`

### Веб-тесты

Запуск через скрипт:
```cmd
run-web-tests.bat
```

Или вручную через Maven:
```cmd
mvn clean test "-Dsurefire.suiteXmlFiles=src/test/resources/testng-web.xml"
```

Запуск отдельного тестового класса:
```cmd
mvn test "-Dtest=WikipediaSearchTest"
```

### Мобильные тесты

Перед запуском мобильных тестов необходимо:

1. Запустить Appium Server: `appium` (или через `start-appium.bat`)
2. Запустить Android эмулятор: `start-emulator.bat`
3. Проверить подключение устройства: `adb devices`
4. Запустить тесты: `run-mobile-tests.bat`

Или вручную через Maven:
```cmd
mvn clean test "-Dsurefire.suiteXmlFiles=src/test/resources/testng-mobile.xml"
```

### Запуск всех тестов

```cmd
mvn clean test "-Dsurefire.suiteXmlFiles=src/test/resources/testng-all.xml"
```

## Отчеты о выполнении

После выполнения тестов отчет TestNG доступен по пути:
```
target/surefire-reports/index.html
```

Файл открывается в браузере для просмотра подробных результатов выполнения тестов, включая:
- Время выполнения каждого теста
- Статус выполнения (PASSED/FAILED)
- Детальную информацию об ошибках
- Статистику выполнения

## Реализованные тестовые сценарии

### Веб-тесты (10 активных сценариев)

**WikipediaMainPageTest** (3 теста):
- `testMainPageElementsDisplayed` - проверка отображения логотипа, меню, поиска
- `testRandomArticleNavigation` - проверка перехода к случайной статье
- `testLanguageLinks` - проверка наличия языковых версий

**WikipediaSearchTest** (6 тестов):
- `testSearchArticle` - поиск статьи по ключевому слову
- `testSearchMultipleArticles` - параметризованный поиск (Автоматизация, Тестирование, Java)
- `testSearchAndVerifyArticleTitle` - проверка заголовка найденной статьи
- `testArticlePageElements` - проверка элементов на странице статьи

**WikipediaArticleTest** (1 тест):
- `testScrollToReferences` - прокрутка статьи до раздела ссылок

### Мобильные тесты (7 сценариев)

**WikipediaMobileTests** (в одном классе для сохранения сессии Appium):

1. `test01_MainScreenDisplayed` - проверка главного экрана
2. `test02_SearchFieldOpens` - проверка открытия поля поиска
3. `test03_SearchArticleByKeyword` - поиск статьи по ключевому слову
4. `test04_OpenArticleFromSearchResults` - открытие статьи из результатов поиска
5. `test05_ArticleContent` - проверка содержимого статьи
6. `test06_ArticleScroll` - прокрутка статьи
7. `test07_SearchMultipleQueries` - параметризованный поиск (Software, Testing, Automation)

## Особенности реализации

### Page Object Model
Все тесты используют паттерн Page Object:
- Локаторы элементов вынесены в отдельные Page-классы
- Методы взаимодействия инкапсулированы
- Тесты содержат только бизнес-логику проверок
- Легкость поддержки при изменении интерфейса

### Ожидания элементов
Используются явные ожидания через WebDriverWait:
- `waitForVisibility` - ожидание видимости элемента
- `waitForClickability` - ожидание возможности клика
- `waitForPresence` - ожидание присутствия в DOM

### Параметризация
TestNG DataProvider используется для параметризованных тестов:
- `WikipediaSearchTest.testSearchMultipleArticles`
- `WikipediaMobileTests.test07_SearchMultipleQueries`

### Конфигурация
Все настройки вынесены в `config.properties`:
- URL сайта, браузер, таймауты
- Параметры Appium и мобильного устройства
- Тестовые данные

## Проверено на окружении

- **ОС**: Windows 11
- **Java**: 17.0.12
- **Maven**: 3.9.11
- **Браузер**: Google Chrome 143.0.7499.41
- **Selenium**: 4.27.0
- **Appium**: 9.3.0
- **Android**: API 30 (Android 11)

