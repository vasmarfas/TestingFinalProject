package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;
import java.util.List;

/**
 * Page Object для экрана поиска мобильного приложения Wikipedia
 */
public class WikipediaMobileSearchScreen {
    private AppiumDriver driver;
    private int explicitWait = ConfigReader.getMobileExplicitWait();

    // Локаторы элементов
    private By searchResults = AppiumBy.id("org.wikipedia:id/page_list_item_title");
    private By emptySearchMessage = AppiumBy.id("org.wikipedia:id/search_empty_message");
    private By searchCloseButton = AppiumBy.id("org.wikipedia:id/search_close_btn");
    private By recentSearches = AppiumBy.id("org.wikipedia:id/recent_searches_list");

    public WikipediaMobileSearchScreen(AppiumDriver driver) {
        this.driver = driver;
    }

    /**
     * Получает список результатов поиска
     */
    public List<WebElement> getSearchResults() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
            wait.until(ExpectedConditions.presenceOfElementLocated(searchResults));
            return driver.findElements(searchResults);
        } catch (Exception e) {
            return List.of();
        }
    }

    /**
     * Проверяет наличие результатов поиска
     */
    public boolean areSearchResultsDisplayed() {
        return !getSearchResults().isEmpty();
    }

    /**
     * Получает количество результатов поиска
     */
    public int getSearchResultsCount() {
        return getSearchResults().size();
    }

    /**
     * Кликает на первый результат поиска
     */
    public void clickFirstSearchResult() {
        List<WebElement> results = getSearchResults();
        if (!results.isEmpty()) {
            results.get(0).click();
        }
    }

    /**
     * Получает текст первого результата поиска
     */
    public String getFirstSearchResultTitle() {
        List<WebElement> results = getSearchResults();
        if (!results.isEmpty()) {
            return results.get(0).getText();
        }
        return "";
    }

    /**
     * Кликает на результат поиска по индексу
     */
    public void clickSearchResult(int index) {
        List<WebElement> results = getSearchResults();
        if (results.size() > index) {
            results.get(index).click();
        }
    }

    /**
     * Проверяет отображение сообщения о пустом поиске
     */
    public boolean isEmptySearchMessageDisplayed() {
        try {
            return driver.findElement(emptySearchMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Закрывает экран поиска
     */
    public void closeSearch() {
        try {
            WebElement closeButton = driver.findElement(searchCloseButton);
            closeButton.click();
        } catch (Exception e) {
            System.out.println("Не удалось закрыть поиск: " + e.getMessage());
        }
    }

    /**
     * Проверяет наличие недавних поисков
     */
    public boolean areRecentSearchesDisplayed() {
        try {
            return driver.findElement(recentSearches).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

