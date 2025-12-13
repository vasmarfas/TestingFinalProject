package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ConfigReader;
import utils.WaitUtils;

import java.util.List;

/**
 * Page Object для страницы статьи Wikipedia
 */
public class WikipediaArticlePage {
    private WebDriver driver;
    private int explicitWait = ConfigReader.getWebExplicitWait();

    // Локаторы элементов
    private By articleTitle = By.id("firstHeading");
    private By articleContent = By.id("mw-content-text");
    private By tocList = By.id("toc");
    private By editButton = By.id("ca-edit");
    private By historyButton = By.id("ca-history");
    private By infobox = By.cssSelector(".infobox");
    private By references = By.cssSelector(".references");
    private By categoryLinks = By.cssSelector("#catlinks a");

    public WikipediaArticlePage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Получает заголовок статьи
     */
    public String getArticleTitle() {
        WebElement title = WaitUtils.waitForVisibility(driver, articleTitle, explicitWait);
        return title.getText();
    }

    /**
     * Проверяет, отображается ли содержимое статьи
     */
    public boolean isArticleContentDisplayed() {
        try {
            return WaitUtils.waitForVisibility(driver, articleContent, explicitWait).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверяет наличие оглавления
     */
    public boolean isTableOfContentsDisplayed() {
        try {
            return driver.findElement(tocList).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверяет наличие кнопки редактирования
     */
    public boolean isEditButtonDisplayed() {
        try {
            return driver.findElement(editButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Кликает на кнопку истории
     */
    public void clickHistoryButton() {
        WaitUtils.waitForClickability(driver, historyButton, explicitWait).click();
    }

    /**
     * Проверяет наличие информационного блока (infobox)
     */
    public boolean isInfoboxDisplayed() {
        try {
            return driver.findElement(infobox).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Прокручивает страницу вниз до ссылок
     */
    public void scrollToReferences() {
        try {
            WebElement refs = driver.findElement(references);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", refs);
            Thread.sleep(500); // Небольшая задержка для стабильности
        } catch (Exception e) {
            System.out.println("Не удалось прокрутить до ссылок: " + e.getMessage());
        }
    }

    /**
     * Проверяет наличие ссылок
     */
    public boolean areReferencesDisplayed() {
        try {
            return driver.findElement(references).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Получает количество категорий статьи
     */
    public int getCategoriesCount() {
        try {
            List<WebElement> categories = driver.findElements(categoryLinks);
            return categories.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Получает заголовок страницы
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Проверяет, содержит ли заголовок страницы определенный текст
     */
    public boolean pageTitleContains(String text) {
        return driver.getTitle().contains(text);
    }

    /**
     * Получает текущий URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

