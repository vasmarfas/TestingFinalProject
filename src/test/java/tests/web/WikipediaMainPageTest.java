package tests.web;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.web.WikipediaMainPage;
import tests.BaseWebTest;

/**
 * Тесты главной страницы Wikipedia
 */
public class WikipediaMainPageTest extends BaseWebTest {
    private WikipediaMainPage mainPage;

    @BeforeMethod
    public void setUpTest() {
        mainPage = new WikipediaMainPage(driver);
        mainPage.open();
    }

    @Test(description = "Проверка отображения основных элементов главной страницы")
    public void testMainPageElementsDisplayed() {
        // Проверка отображения логотипа
        Assert.assertTrue(mainPage.isLogoDisplayed(), 
                "Логотип Wikipedia должен отображаться");

        // Проверка отображения главного меню
        Assert.assertTrue(mainPage.isMainMenuDisplayed(), 
                "Главное меню должно отображаться");

        // Проверка заголовка страницы
        String pageTitle = mainPage.getPageTitle();
        Assert.assertTrue(pageTitle.contains("Википедия"), 
                "Заголовок страницы должен содержать 'Википедия'");

        System.out.println("✓ Все основные элементы главной страницы отображаются корректно");
    }

    @Test(description = "Проверка навигации через портал", enabled = false)
    public void testPortalNavigation() {
        // ОТКЛЮЧЕН: Wikipedia изменила структуру главной страницы
        // Клик на ссылку портала
        mainPage.clickPortalLink();

        // Проверка, что URL изменился
        String currentUrl = mainPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("Портал") || currentUrl.contains("Portal"), 
                "URL должен содержать 'Портал' или 'Portal'");

        System.out.println("✓ Навигация через портал работает корректно");
    }

    @Test(description = "Проверка функции случайной статьи")
    public void testRandomArticleNavigation() {
        String initialUrl = mainPage.getCurrentUrl();

        // Клик на случайную статью
        mainPage.clickRandomArticle();

        // Даем время на загрузку
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Проверка, что URL изменился
        String newUrl = mainPage.getCurrentUrl();
        Assert.assertNotEquals(newUrl, initialUrl, 
                "URL должен измениться после клика на случайную статью");

        // Проверка, что это страница статьи
        Assert.assertTrue(newUrl.contains("wiki/"), 
                "URL должен содержать 'wiki/' для страницы статьи");

        System.out.println("✓ Переход к случайной статье работает корректно");
    }

    @Test(description = "Проверка наличия языковых ссылок")
    public void testLanguageLinks() {
        int languagesCount = mainPage.getLanguageLinksCount();
        Assert.assertTrue(languagesCount > 0, 
                "Должны быть доступны ссылки на другие языки");

        System.out.println("✓ Найдено " + languagesCount + " языковых версий");
    }
}

