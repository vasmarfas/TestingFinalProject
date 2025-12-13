package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;

import java.time.Duration;

/**
 * Базовый класс для веб-тестов
 */
public class BaseWebTest {
    protected WebDriver driver;

    @BeforeClass
    public void setUp() {
        String browser = ConfigReader.getWebBrowser();
        
        // Инициализация драйвера в зависимости от браузера
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
                driver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Неподдерживаемый браузер: " + browser);
        }

        // Установка таймаутов
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getWebImplicitWait())
        );
        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(ConfigReader.getWebPageLoadTimeout())
        );
        
        // Максимизация окна
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

