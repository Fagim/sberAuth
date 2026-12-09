package sber.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class SberAuthPage extends SberMainPage {

    @FindBy(how = How.XPATH, using = "//button[@aria-label='По логину и паролю']")
    WebElement authWithLoginAndPassword;

    @FindBy(how = How.XPATH, using = "//div[@data-testid='input-text-wrapper']//input")
    WebElement loginField;

    @FindBy(how = How.XPATH, using = "//div[@data-testid='input-password-wrapper']//input")
    WebElement passwordField;

    @FindBy(how = How.XPATH, using = "//button[@data-testid='button-continue']")
    WebElement clickAuth;
    @FindBy(how = How.XPATH, using = "//div[@id='password-error']")
    WebElement errorText;

    public SberAuthPage(WebDriver chromeDriver) {
        super(chromeDriver);
    }

    public void clickLoginPasswordAuth() {
        wait.until(ExpectedConditions.elementToBeClickable(authWithLoginAndPassword)).click();
    }

    public void inputLogin(String login, String password) {
        WebElement loginEl = wait.until(ExpectedConditions.visibilityOf(loginField));
        loginEl.clear();
        loginEl.sendKeys(login);

        WebElement passwordEl = wait.until(ExpectedConditions.visibilityOf(passwordField));
        passwordEl.clear();
        passwordEl.sendKeys(password);
    }

    public void clickEnter() {
        wait.until(ExpectedConditions.elementToBeClickable(clickAuth)).click();
    }

    public String waitForAuthorizationError() {
        return wait.until(ExpectedConditions.visibilityOf(errorText)).getText().trim();
    }
}
