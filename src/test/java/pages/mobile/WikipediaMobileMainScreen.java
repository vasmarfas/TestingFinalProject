package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;

/**
 * Page Object для главного экрана мобильного приложения Wikipedia
 */
public class WikipediaMobileMainScreen {
    private AppiumDriver driver;
    private int explicitWait = ConfigReader.getMobileExplicitWait();

    // Локаторы элементов
    private By searchContainer = AppiumBy.id("org.wikipedia:id/search_container");
    private By searchInput = AppiumBy.id("org.wikipedia:id/search_src_text");
    private By skipButton = AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button");
    private By mainToolbar = AppiumBy.id("org.wikipedia:id/main_toolbar");
    private By navigationMenu = AppiumBy.accessibilityId("More");
    private By todayFeedCard = AppiumBy.id("org.wikipedia:id/view_card_header_title");

    public WikipediaMobileMainScreen(AppiumDriver driver) {
        this.driver = driver;
    }

    /**
     * Пропускает онбординг при первом запуске
     */
    public void skipOnboarding() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement skip = wait.until(ExpectedConditions.presenceOfElementLocated(skipButton));
            skip.click();
            System.out.println("✓ Онбординг пропущен");
        } catch (Exception e) {
            System.out.println("Онбординг не отображается или уже был пройден");
        }
    }

    /**
     * Проверяет отображение контейнера поиска
     */
    public boolean isSearchContainerDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(searchContainer));
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверяет что поле поиска доступно (после клика на контейнер)
     */
    public boolean isSearchInputAvailable() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(searchInput));
            return input.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Кликает на поле поиска
     */
    public void clickSearchContainer() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(searchContainer));
        element.click();
    }

    /**
     * Вводит текст в поле поиска
     */
    public void enterSearchQuery(String query) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(query);
    }

    /**
     * Выполняет поиск
     */
    public void search(String query) {
        clickSearchContainer();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        enterSearchQuery(query);
    }

    /**
     * Проверяет отображение панели инструментов
     */
    public boolean isMainToolbarDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
            return wait.until(ExpectedConditions.presenceOfElementLocated(mainToolbar)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверяет отображение карточек ленты
     */
    public boolean isTodayFeedDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
            return wait.until(ExpectedConditions.presenceOfElementLocated(todayFeedCard)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Открывает меню навигации
     */
    public void openNavigationMenu() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
            WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(navigationMenu));
            menu.click();
        } catch (Exception e) {
            System.out.println("Не удалось открыть меню навигации: " + e.getMessage());
        }
    }
}

