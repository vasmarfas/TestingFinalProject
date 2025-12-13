package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.WaitUtils;

import java.time.Duration;
import java.util.List;

/**
 * Page Object для главной страницы Wikipedia
 */
public class WikipediaMainPage {
    private WebDriver driver;
    private int explicitWait = ConfigReader.getWebExplicitWait();

    // Локаторы элементов
    private By searchInput = By.id("searchInput");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By logo = By.className("mw-wiki-logo");
    private By mainMenu = By.id("p-navigation");
    private By randomArticleLink = By.id("n-randompage");
    private By portalLink = By.linkText("Тематические порталы");
    private By languageLinks = By.cssSelector(".interlanguage-link");
    private By featuredArticle = By.id("mp-tfa");

    public WikipediaMainPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Открывает главную страницу Wikipedia
     */
    public void open() {
        driver.get(ConfigReader.getWebBaseUrl());
    }

    /**
     * Вводит текст в поле поиска
     */
    public void enterSearchQuery(String query) {
        WebElement input = WaitUtils.waitForVisibility(driver, searchInput, explicitWait);
        input.clear();
        input.sendKeys(query);
    }

    /**
     * Нажимает кнопку поиска
     */
    public void clickSearchButton() {
        // Используем Enter вместо клика, так как интерфейс Wikipedia изменился
        WebElement input = driver.findElement(searchInput);
        input.sendKeys(Keys.ENTER);
    }

    /**
     * Выполняет поиск статьи
     */
    public void searchArticle(String query) {
        enterSearchQuery(query);
        // Отправляем Enter для поиска
        WebElement input = driver.findElement(searchInput);
        input.sendKeys(Keys.ENTER);
    }

    /**
     * Проверяет, отображается ли логотип
     */
    public boolean isLogoDisplayed() {
        try {
            return WaitUtils.waitForVisibility(driver, logo, explicitWait).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверяет наличие главного меню
     */
    public boolean isMainMenuDisplayed() {
        try {
            return WaitUtils.waitForVisibility(driver, mainMenu, explicitWait).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Кликает на ссылку "Случайная статья"
     */
    public void clickRandomArticle() {
        WaitUtils.waitForClickability(driver, randomArticleLink, explicitWait).click();
    }

    /**
     * Кликает на ссылку "Портал"
     */
    public void clickPortalLink() {
        WaitUtils.waitForClickability(driver, portalLink, explicitWait).click();
    }

    /**
     * Получает количество доступных языков
     */
    public int getLanguageLinksCount() {
        List<WebElement> links = driver.findElements(languageLinks);
        return links.size();
    }

    /**
     * Проверяет наличие избранной статьи
     */
    public boolean isFeaturedArticleDisplayed() {
        try {
            return driver.findElement(featuredArticle).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Получает заголовок страницы
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Получает текущий URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Проверяет, содержит ли URL определенный текст
     */
    public boolean urlContains(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        return wait.until(ExpectedConditions.urlContains(text));
    }
}

