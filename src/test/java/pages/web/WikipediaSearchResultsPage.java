package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ConfigReader;
import utils.WaitUtils;

import java.util.List;

/**
 * Page Object для страницы результатов поиска Wikipedia
 */
public class WikipediaSearchResultsPage {
    private WebDriver driver;
    private int explicitWait = ConfigReader.getWebExplicitWait();

    // Локаторы элементов
    private By searchResults = By.cssSelector(".mw-search-result");
    private By noResultsMessage = By.cssSelector(".mw-search-nonefound");
    private By firstSearchResult = By.cssSelector(".mw-search-result-heading a");

    public WikipediaSearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Получает количество результатов поиска
     */
    public int getSearchResultsCount() {
        try {
            List<WebElement> results = driver.findElements(searchResults);
            return results.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Проверяет наличие результатов поиска
     */
    public boolean areSearchResultsDisplayed() {
        try {
            return WaitUtils.waitForVisibility(driver, searchResults, explicitWait).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Кликает на первый результат поиска
     */
    public void clickFirstSearchResult() {
        WaitUtils.waitForClickability(driver, firstSearchResult, explicitWait).click();
    }

    /**
     * Проверяет наличие сообщения об отсутствии результатов
     */
    public boolean isNoResultsMessageDisplayed() {
        try {
            return driver.findElement(noResultsMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Получает текст первого результата
     */
    public String getFirstResultTitle() {
        try {
            WebElement firstResult = WaitUtils.waitForVisibility(driver, firstSearchResult, explicitWait);
            return firstResult.getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Получает заголовок страницы
     */
    public String getPageTitle() {
        return driver.getTitle();
    }
}

