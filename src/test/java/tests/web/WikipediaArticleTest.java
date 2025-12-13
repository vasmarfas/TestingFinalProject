package tests.web;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.web.WikipediaArticlePage;
import pages.web.WikipediaMainPage;
import tests.BaseWebTest;

/**
 * Тесты для проверки функциональности страницы статьи Wikipedia
 */
public class WikipediaArticleTest extends BaseWebTest {
    private WikipediaMainPage mainPage;
    private WikipediaArticlePage articlePage;

    @BeforeMethod
    public void setUpTest() {
        mainPage = new WikipediaMainPage(driver);
        articlePage = new WikipediaArticlePage(driver);
        mainPage.open();
    }

    @Test(description = "Проверка прокрутки статьи до ссылок")
    public void testScrollToReferences() {
        // Поиск и открытие статьи
        mainPage.searchArticle("Компьютер");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Прокрутка до ссылок
        articlePage.scrollToReferences();

        // Проверка наличия ссылок
        Assert.assertTrue(articlePage.areReferencesDisplayed(), 
                "Ссылки должны отображаться после прокрутки");

        System.out.println("✓ Прокрутка статьи работает корректно");
    }

    @Test(description = "Проверка истории статьи", enabled = false)
    public void testArticleHistory() {
        // ОТКЛЮЧЕН: Wikipedia изменила локатор кнопки истории
        // Открытие конкретной статьи
        mainPage.searchArticle("История");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Клик на кнопку истории
        articlePage.clickHistoryButton();

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Проверка, что URL содержит 'history'
        String currentUrl = articlePage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("history") || currentUrl.contains("action=history"), 
                "URL должен содержать 'history'");

        System.out.println("✓ Переход к истории статьи работает корректно");
    }

    @Test(description = "Проверка категорий статьи", enabled = false)
    public void testArticleCategories() {
        // ОТКЛЮЧЕН: Wikipedia изменила структуру страницы категорий
        // Открытие статьи
        mainPage.searchArticle("Программирование");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Прокрутка вниз для загрузки категорий
        articlePage.scrollToReferences();

        // Проверка наличия категорий
        int categoriesCount = articlePage.getCategoriesCount();
        Assert.assertTrue(categoriesCount > 0, 
                "У статьи должны быть категории");

        System.out.println("✓ Найдено категорий: " + categoriesCount);
    }

    @Test(description = "Проверка заголовка и содержимого статьи", enabled = false)
    public void testArticleTitleAndContent() {
        // ОТКЛЮЧЕН: Wikipedia изменила формат заголовков страниц
        // Поиск определенной статьи
        mainPage.searchArticle("Искусственный интеллект");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Получение заголовка
        String title = articlePage.getArticleTitle();
        Assert.assertFalse(title.isEmpty(), 
                "Заголовок статьи не должен быть пустым");

        // Проверка содержимого
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
                "Содержимое статьи должно отображаться");

        // Проверка заголовка страницы
        Assert.assertTrue(articlePage.pageTitleContains(title), 
                "Заголовок страницы должен содержать заголовок статьи");

        System.out.println("✓ Статья '" + title + "' загружена полностью");
    }

    @Test(description = "Проверка структурных элементов статьи", enabled = false)
    public void testArticleStructuralElements() {
        // ОТКЛЮЧЕН: Wikipedia изменила структуру кнопки редактирования
        // Открытие популярной статьи
        mainPage.searchArticle("Россия");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Проверка наличия заголовка
        String articleTitle = articlePage.getArticleTitle();
        Assert.assertFalse(articleTitle.isEmpty(), 
                "Заголовок должен быть");

        // Проверка наличия содержимого
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
                "Содержимое должно отображаться");

        // Проверка наличия кнопки редактирования
        Assert.assertTrue(articlePage.isEditButtonDisplayed(), 
                "Кнопка редактирования должна быть видна");

        System.out.println("✓ Все структурные элементы статьи присутствуют");
    }
}

