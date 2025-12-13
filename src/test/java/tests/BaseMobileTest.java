package tests;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Базовый класс для мобильных тестов
 */
public class BaseMobileTest {
    protected AppiumDriver driver;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        // Настройка capabilities для Android
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(ConfigReader.getMobilePlatformName());
        options.setPlatformVersion(ConfigReader.getMobilePlatformVersion());
        options.setDeviceName(ConfigReader.getMobileDeviceName());
        options.setAppPackage(ConfigReader.getMobileAppPackage());
        options.setAppActivity(ConfigReader.getMobileAppActivity());
        options.setAutomationName(ConfigReader.getMobileAutomationName());
        
        // Дополнительные настройки
        options.setNoReset(true); // Не сбрасывать состояние приложения
        options.setFullReset(false); // Не переустанавливать приложение
        options.setNewCommandTimeout(Duration.ofSeconds(300));
        
        // Инициализация драйвера
        driver = new AndroidDriver(
                new URL(ConfigReader.getAppiumServerUrl()), 
                options
        );

        // Установка неявного ожидания
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getMobileImplicitWait())
        );

        System.out.println("✓ Мобильный драйвер успешно инициализирован");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✓ Мобильный драйвер закрыт");
        }
    }
}

