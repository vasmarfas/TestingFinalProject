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
 * Page Object для экрана статьи мобильного приложения Wikipedia
 */
public class WikipediaMobileArticleScreen {
    private AppiumDriver driver;
    private int explicitWait = ConfigReader.getMobileExplicitWait();

    // Локаторы элементов
    private By articleTitle = AppiumBy.id("org.wikipedia:id/view_page_title_text");
    private By articleContent = AppiumBy.className("android.webkit.WebView");
    private By saveButton = AppiumBy.accessibilityId("Save");
    private By backButton = AppiumBy.accessibilityId("Navigate up");
    private By tabsButton = AppiumBy.id("org.wikipedia:id/page_toolbar_button_tabs");
    private By languageButton = AppiumBy.id("org.wikipedia:id/page_toolbar_button_lang");

    public WikipediaMobileArticleScreen(AppiumDriver driver) {
        this.driver = driver;
    }

    /**
     * Получает заголовок статьи
     */
    public String getArticleTitle() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
            WebElement title = wait.until(ExpectedConditions.presenceOfElementLocated(articleTitle));
            return title.getText();
        } catch (Exception e) {
            System.out.println("Не удалось получить заголовок статьи: " + e.getMessage());
            return "";
        }
    }

    /**
     * Проверяет отображение заголовка статьи
     */
    public boolean isArticleTitleDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
            return wait.until(ExpectedConditions.presenceOfElementLocated(articleTitle)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Проверяет отображение содержимого статьи
     */
    public boolean isArticleContentDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
            return wait.until(ExpectedConditions.presenceOfElementLocated(articleContent)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Прокручивает статью вниз
     */
    public void scrollArticleDown() {
        try {
            // Используем gestures для прокрутки
            driver.executeScript("mobile: scrollGesture", 
                java.util.Map.of(
                    "left", 100,
                    "top", 100,
                    "width", 200,
                    "height", 400,
                    "direction", "down",
                    "percent", 3.0
                )
            );
        } catch (Exception e) {
            System.out.println("Не удалось прокрутить статью: " + e.getMessage());
        }
    }

    /**
     * Кликает на кнопку сохранения
     */
    public void clickSaveButton() {
        try {
            WebElement save = driver.findElement(saveButton);
            save.click();
        } catch (Exception e) {
            System.out.println("Не удалось нажать кнопку сохранения: " + e.getMessage());
        }
    }

    /**
     * Кликает на кнопку "Назад"
     */
    public void clickBackButton() {
        try {
            WebElement back = driver.findElement(backButton);
            back.click();
        } catch (Exception e) {
            System.out.println("Не удалось нажать кнопку 'Назад': " + e.getMessage());
        }
    }

    /**
     * Проверяет наличие кнопки языка
     */
    public boolean isLanguageButtonDisplayed() {
        try {
            return driver.findElement(languageButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Кликает на кнопку языка
     */
    public void clickLanguageButton() {
        try {
            WebElement langButton = driver.findElement(languageButton);
            langButton.click();
        } catch (Exception e) {
            System.out.println("Не удалось нажать кнопку языка: " + e.getMessage());
        }
    }

    /**
     * Проверяет наличие кнопки вкладок
     */
    public boolean isTabsButtonDisplayed() {
        try {
            return driver.findElement(tabsButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

