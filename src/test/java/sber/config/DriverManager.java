package sber.config;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class DriverManager {

    private static WebDriver chromeDriver;

    public static WebDriver getWebDriver() {
        if (chromeDriver == null) {
            ChromeOptions options = new ChromeOptions();
            options.setPageLoadStrategy(PageLoadStrategy.EAGER);
            options.setAcceptInsecureCerts(true);
            options.addArguments("--ignore-certificate-errors");
            options.addArguments("--ignore-ssl-errors=yes");
            options.addArguments("--allow-running-insecure-content");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-blink-features=AutomationControlled");

            chromeDriver = new ChromeDriver(options);
            chromeDriver.manage().timeouts().implicitlyWait(Duration.ZERO);
            chromeDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
            chromeDriver.manage().window().maximize();
        }
        return chromeDriver;
    }

    public static void quitWebDriver() {
        if (chromeDriver != null) {
            try {
                chromeDriver.quit();
            } catch (Exception e) {
                System.out.println("Ошибка при закрытии браузера" + e.getMessage());
            } finally {
                chromeDriver = null;
            }
        }
    }

}
