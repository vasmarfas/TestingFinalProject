package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.mobile.WikipediaMobileArticleScreen;
import pages.mobile.WikipediaMobileMainScreen;
import pages.mobile.WikipediaMobileSearchScreen;
import tests.BaseMobileTest;

/**
 * Все мобильные тесты Wikipedia в одном классе (одна сессия Appium)
 */
public class WikipediaMobileTests extends BaseMobileTest {
    private WikipediaMobileMainScreen mainScreen;
    private WikipediaMobileSearchScreen searchScreen;
    private WikipediaMobileArticleScreen articleScreen;

    @BeforeClass
    public void setUpPages() {
        mainScreen = new WikipediaMobileMainScreen(driver);
        searchScreen = new WikipediaMobileSearchScreen(driver);
        articleScreen = new WikipediaMobileArticleScreen(driver);
        
        // Пропускаем онбординг один раз для всего класса
        mainScreen.skipOnboarding();
    }

    /**
     * Перезапускает приложение и пересоздает Page Objects
     */
    private void restartApp() {
        try {
            AndroidDriver androidDriver = (AndroidDriver) driver;
            
            // Активируем приложение (без terminateApp чтобы не ломать сессию)
            androidDriver.activateApp("org.wikipedia");
            Thread.sleep(5000); // Ждем загрузки приложения
            
            // Пересоздаем Page Objects после перезапуска
            mainScreen = new WikipediaMobileMainScreen(driver);
            searchScreen = new WikipediaMobileSearchScreen(driver);
            articleScreen = new WikipediaMobileArticleScreen(driver);
            
            mainScreen.skipOnboarding();
            
            // Возвращаемся на главный экран (нажимаем назад несколько раз на случай если открылась статья)
            for (int i = 0; i < 5; i++) {
                try {
                    if (mainScreen.isSearchContainerDisplayed()) {
                        Thread.sleep(2000); // Пауза для стабилизации
                        break; // Нашли контейнер поиска
                    }
                } catch (Exception e) {
                    // Элемент не найден, продолжаем навигацию назад
                }
                driver.navigate().back();
                Thread.sleep(2000);
            }
            
            // Ждем загрузки главного экрана с повторными попытками
            boolean mainScreenFound = false;
            for (int i = 0; i < 20; i++) {
                try {
                    if (mainScreen.isSearchContainerDisplayed()) {
                        mainScreenFound = true;
                        break; // Нашли главный экран
                    }
                } catch (Exception e) {
                    // Элемент еще не найден, продолжаем ждать
                }
                Thread.sleep(1000);
            }
            
            // Если не нашли главный экран, пробуем еще раз нажать назад
            if (!mainScreenFound) {
                try {
                    driver.navigate().back();
                    Thread.sleep(3000);
                } catch (Exception e) {
                    // Игнорируем ошибки
                }
            }
            
            // Финальная проверка что мы на главном экране
            for (int i = 0; i < 10; i++) {
                try {
                    if (mainScreen.isSearchContainerDisplayed()) {
                        Thread.sleep(2000); // Финальная пауза для полной загрузки
                        return; // Успешно на главном экране
                    }
                } catch (Exception e) {
                    // Продолжаем ждать
                }
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            System.out.println("Ошибка перезапуска приложения: " + e.getMessage());
        }
    }

    /**
     * Вспомогательный метод для возврата на главный экран
     */
    private void returnToMainScreen() {
        try {
            // Проверяем, не находимся ли мы уже на главном экране
            if (mainScreen.isSearchContainerDisplayed()) {
                return;
            }
            
            // Если мы на экране статьи - возвращаемся назад
            try {
                if (articleScreen.isArticleTitleDisplayed()) {
                    driver.navigate().back();
                    Thread.sleep(2000);
                }
            } catch (Exception e) {
                // Не на экране статьи, продолжаем
            }
            
            // Если мы на экране результатов поиска - возвращаемся назад
            try {
                if (searchScreen.areSearchResultsDisplayed()) {
                    driver.navigate().back();
                    Thread.sleep(2000);
                }
            } catch (Exception e) {
                // Не на экране результатов, продолжаем
            }
            
            // Дополнительные попытки вернуться на главный экран
            for (int i = 0; i < 5; i++) {
                try {
                    if (mainScreen.isSearchContainerDisplayed()) {
                        Thread.sleep(1000); // Пауза для стабилизации
                        break;
                    }
                } catch (Exception e) {
                    // Продолжаем навигацию
                }
                driver.navigate().back();
                Thread.sleep(2000);
            }
            
            // Финальная проверка что мы на главном экране
            for (int i = 0; i < 10; i++) {
                try {
                    if (mainScreen.isSearchContainerDisplayed()) {
                        return; // Успешно на главном экране
                    }
                } catch (Exception e) {
                    // Продолжаем ждать
                }
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при возврате на главный экран: " + e.getMessage());
        }
    }

    @Test(priority = 1, description = "Проверка отображения главного экрана")
    public void test01_MainScreenDisplayed() {
        Assert.assertTrue(mainScreen.isSearchContainerDisplayed(),
                "Контейнер поиска должен отображаться");
        Assert.assertTrue(mainScreen.isMainToolbarDisplayed(),
                "Панель инструментов должна отображаться");
        System.out.println("✓ Главный экран отображается корректно");
    }

    @Test(priority = 2, description = "Проверка открытия поля поиска")
    public void test02_SearchFieldOpens() {
        returnToMainScreen();
        
        mainScreen.clickSearchContainer();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(mainScreen.isSearchContainerDisplayed(),
                "Поле поиска должно быть активно");
        
        System.out.println("✓ Поле поиска открывается корректно");
        
        // Возврат на главный экран
        driver.navigate().back();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test(priority = 3, description = "Поиск статьи по ключевому слову")
    public void test03_SearchArticleByKeyword() {
        returnToMainScreen();
        
        String searchQuery = "Java";
        mainScreen.search(searchQuery);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(searchScreen.areSearchResultsDisplayed(),
                "Результаты поиска должны отображаться");
        
        int resultsCount = searchScreen.getSearchResultsCount();
        Assert.assertTrue(resultsCount > 0,
                "Должен быть хотя бы один результат");
        
        System.out.println("✓ Поиск 'Java': найдено " + resultsCount + " результатов");
        
        returnToMainScreen();
    }

    @Test(priority = 4, description = "Открытие статьи из результатов поиска")
    public void test04_OpenArticleFromSearchResults() {
        // Перезапускаем приложение для надежности
        restartApp();
        
        // Проверяем что мы на главном экране
        Assert.assertTrue(mainScreen.isSearchContainerDisplayed(),
                "Должны быть на главном экране перед поиском");
        
        String searchQuery = "Python";
        mainScreen.search(searchQuery);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(searchScreen.areSearchResultsDisplayed(),
                "Должны быть результаты поиска");

        String firstResultTitle = searchScreen.getFirstSearchResultTitle();
        Assert.assertFalse(firstResultTitle.isEmpty(),
                "Заголовок первого результата не должен быть пустым");

        searchScreen.clickFirstSearchResult();

        // Увеличено время ожидания загрузки статьи
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Ждем появления заголовка статьи с повторными попытками
        boolean titleFound = false;
        for (int i = 0; i < 10; i++) {
            if (articleScreen.isArticleTitleDisplayed()) {
                titleFound = true;
                break;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        Assert.assertTrue(titleFound,
                "Заголовок статьи должен отображаться");

        String articleTitle = articleScreen.getArticleTitle();
        System.out.println("✓ Статья '" + articleTitle + "' открыта успешно");
    }

    @Test(priority = 5, description = "Проверка содержимого статьи")
    public void test05_ArticleContent() {
        // Перезапускаем приложение для надежности
        restartApp();
        
        // Проверяем что мы на главном экране
        Assert.assertTrue(mainScreen.isSearchContainerDisplayed(),
                "Должны быть на главном экране перед поиском");
        
        String searchQuery = "Android";
        mainScreen.search(searchQuery);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        searchScreen.clickFirstSearchResult();

        // Увеличено время ожидания загрузки статьи
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Ждем появления заголовка статьи с повторными попытками
        boolean titleFound = false;
        for (int i = 0; i < 10; i++) {
            if (articleScreen.isArticleTitleDisplayed()) {
                titleFound = true;
                break;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        Assert.assertTrue(titleFound,
                "Заголовок статьи должен отображаться");
        Assert.assertTrue(articleScreen.isArticleContentDisplayed(),
                "Содержимое статьи должно отображаться");
        
        System.out.println("✓ Содержимое статьи отображается корректно");
    }

    @Test(priority = 6, description = "Проверка прокрутки статьи")
    public void test06_ArticleScroll() {
        // Перезапускаем приложение для надежности
        restartApp();
        
        // Проверяем что мы на главном экране
        Assert.assertTrue(mainScreen.isSearchContainerDisplayed(),
                "Должны быть на главном экране перед поиском");
        
        String searchQuery = "Computer";
        mainScreen.search(searchQuery);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        searchScreen.clickFirstSearchResult();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(articleScreen.isArticleContentDisplayed(),
                "Содержимое статьи должно быть загружено");

        articleScreen.scrollArticleDown();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(articleScreen.isArticleContentDisplayed(),
                "Содержимое должно отображаться после прокрутки");

        System.out.println("✓ Прокрутка статьи работает корректно");
    }

    @DataProvider(name = "searchQueries")
    public Object[][] getSearchQueries() {
        return new Object[][] {
                {"Software"},
                {"Testing"},
                {"Automation"}
        };
    }

    @Test(priority = 7, description = "Параметризованный поиск различных статей",
          dataProvider = "searchQueries")
    public void test07_SearchMultipleQueries(String query) {
        // Перезапускаем приложение для надежности (только для первой итерации)
        if (query.equals("Software")) {
            restartApp();
        } else {
            // Для остальных итераций просто возвращаемся на главный экран
            returnToMainScreen();
        }
        
        // Проверяем что мы на главном экране
        Assert.assertTrue(mainScreen.isSearchContainerDisplayed(),
                "Должны быть на главном экране перед поиском");
        
        // Дополнительная пауза для стабилизации перед поиском
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        mainScreen.search(query);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(searchScreen.areSearchResultsDisplayed(),
                "Результаты поиска для '" + query + "' должны отображаться");

        System.out.println("✓ Поиск '" + query + "': результаты найдены");
        
        // Возврат на главный экран для следующей итерации
        if (!query.equals("Automation")) {
            returnToMainScreen();
        }
    }
}

