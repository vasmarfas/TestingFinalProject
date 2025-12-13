package tests.web;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.WikipediaArticlePage;
import pages.web.WikipediaMainPage;
import pages.web.WikipediaSearchResultsPage;
import tests.BaseWebTest;
import utils.ConfigReader;

/**
 * Тесты поиска в Wikipedia
 */
public class WikipediaSearchTest extends BaseWebTest {
    private WikipediaMainPage mainPage;
    private WikipediaSearchResultsPage searchResultsPage;
    private WikipediaArticlePage articlePage;

    @BeforeMethod
    public void setUpTest() {
        mainPage = new WikipediaMainPage(driver);
        searchResultsPage = new WikipediaSearchResultsPage(driver);
        articlePage = new WikipediaArticlePage(driver);
        mainPage.open();
    }

    @Test(description = "Поиск статьи по ключевому слову")
    public void testSearchArticle() {
        String searchQuery = ConfigReader.getTestArticleTitle();

        // Выполнение поиска
        mainPage.searchArticle(searchQuery);

        // Ожидание загрузки страницы статьи
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Проверка, что открылась страница со статьей или результатами
        String currentUrl = mainPage.getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains(searchQuery) || currentUrl.contains("search"),
                "URL должен содержать поисковый запрос или 'search'"
        );

        System.out.println("✓ Поиск статьи '" + searchQuery + "' выполнен успешно");
    }

    @DataProvider(name = "searchQueries")
    public Object[][] getSearchQueries() {
        return new Object[][] {
                {"Автоматизация"},
                {"Тестирование"},
                {"Java"}
        };
    }

    @Test(description = "Параметризованный поиск различных статей", 
          dataProvider = "searchQueries")
    public void testSearchMultipleArticles(String query) {
        // Выполнение поиска
        mainPage.searchArticle(query);

        // Небольшая задержка для загрузки
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Проверка, что поиск выполнен
        String currentUrl = mainPage.getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains("wiki/") || currentUrl.contains("search"),
                "Поиск должен привести к статье или странице результатов"
        );

        System.out.println("✓ Поиск по запросу '" + query + "' выполнен успешно");
    }

    @Test(description = "Проверка заголовка найденной статьи")
    public void testSearchAndVerifyArticleTitle() {
        String searchQuery = "Selenium";

        // Выполнение поиска
        mainPage.searchArticle(searchQuery);

        // Ожидание загрузки
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Если попали на страницу результатов, кликаем на первый результат
        if (driver.getCurrentUrl().contains("search")) {
            if (searchResultsPage.areSearchResultsDisplayed()) {
                searchResultsPage.clickFirstSearchResult();
                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        // Проверка заголовка статьи
        String articleTitle = articlePage.getArticleTitle();
        Assert.assertFalse(articleTitle.isEmpty(), 
                "Заголовок статьи не должен быть пустым");

        // Проверка, что содержимое статьи отображается
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
                "Содержимое статьи должно отображаться");

        System.out.println("✓ Статья '" + articleTitle + "' открыта и отображается корректно");
    }

    @Test(description = "Проверка наличия элементов на странице статьи")
    public void testArticlePageElements() {
        String searchQuery = "Python";

        // Поиск и открытие статьи
        mainPage.searchArticle(searchQuery);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Если на странице результатов, переходим к первой статье
        if (driver.getCurrentUrl().contains("search")) {
            if (searchResultsPage.areSearchResultsDisplayed()) {
                searchResultsPage.clickFirstSearchResult();
                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        // Проверка наличия заголовка
        Assert.assertFalse(articlePage.getArticleTitle().isEmpty(), 
                "Заголовок статьи должен быть");

        // Проверка наличия кнопки редактирования
        Assert.assertTrue(articlePage.isEditButtonDisplayed(), 
                "Кнопка редактирования должна отображаться");

        // Проверка наличия содержимого
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
                "Содержимое статьи должно отображаться");

        System.out.println("✓ Все элементы страницы статьи отображаются корректно");
    }
}

