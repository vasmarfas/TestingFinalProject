package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Утилита для чтения конфигурационных параметров из config.properties
 */
public class ConfigReader {
    private static Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("Не удалось найти config.properties");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении config.properties: " + e.getMessage());
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static int getIntProperty(String key) {
        return Integer.parseInt(properties.getProperty(key));
    }

    // Web properties
    public static String getWebBaseUrl() {
        return getProperty("web.base.url");
    }

    public static String getWebBrowser() {
        return getProperty("web.browser");
    }

    public static int getWebImplicitWait() {
        return getIntProperty("web.implicit.wait");
    }

    public static int getWebExplicitWait() {
        return getIntProperty("web.explicit.wait");
    }

    public static int getWebPageLoadTimeout() {
        return getIntProperty("web.page.load.timeout");
    }

    // Mobile properties
    public static String getAppiumServerUrl() {
        return getProperty("appium.server.url");
    }

    public static String getMobilePlatformName() {
        return getProperty("mobile.platform.name");
    }

    public static String getMobilePlatformVersion() {
        return getProperty("mobile.platform.version");
    }

    public static String getMobileDeviceName() {
        return getProperty("mobile.device.name");
    }

    public static String getMobileAppPackage() {
        return getProperty("mobile.app.package");
    }

    public static String getMobileAppActivity() {
        return getProperty("mobile.app.activity");
    }

    public static String getMobileAutomationName() {
        return getProperty("mobile.automation.name");
    }

    public static int getMobileImplicitWait() {
        return getIntProperty("mobile.implicit.wait");
    }

    public static int getMobileExplicitWait() {
        return getIntProperty("mobile.explicit.wait");
    }

    // Test data
    public static String getTestSearchQuery() {
        return getProperty("test.search.query");
    }

    public static String getTestSearchQueryEn() {
        return getProperty("test.search.query.en");
    }

    public static String getTestArticleTitle() {
        return getProperty("test.article.title");
    }
}

