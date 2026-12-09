package sber.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SberMainPage {

    protected final WebDriver chromedriver;
    protected final WebDriverWait wait;

    public SberMainPage(WebDriver chromeDriver) {
        this.chromedriver = chromeDriver;
        this.wait = new WebDriverWait(chromeDriver, Duration.ofSeconds(30));
    }

    @FindBy(how = How.XPATH, using = "//button[@aria-label='Перейти в СберБанк Онлайн']")
    WebElement openAuth;

    public void clickOpenAuth() {
        wait.until(ExpectedConditions.elementToBeClickable(openAuth)).click();
    }

}
