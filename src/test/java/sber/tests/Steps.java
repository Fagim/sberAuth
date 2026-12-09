package sber.tests;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import sber.config.DriverManager;
import sber.config.Properties;
import sber.page.SberAuthPage;
import sber.page.SberMainPage;

public class Steps {

    private SberMainPage sberMainPage;
    private SberAuthPage sberAuthPage;
    private WebDriver chromeDriver;
    @Before
    public void initPage() {
        chromeDriver = DriverManager.getWebDriver();
        sberMainPage = PageFactory.initElements(chromeDriver, SberMainPage.class);
        sberAuthPage = PageFactory.initElements(chromeDriver, SberAuthPage.class);
    }


    @Given("Открыть страницу Сбербанк")
    public void openMainPage() {
        chromeDriver.get(Properties.testsProperties.sberUrl());
    }

    @When("Перейти на страницу авторизации")
    public void openAuthPage() {
        sberMainPage.clickOpenAuth();
    }

    @And("Выбрать вход по логину и паролю")
    public void chooseAuth() {
        sberAuthPage.clickLoginPasswordAuth();
    }

    @And("Ввести логин {string} и пароль {string}")
    public void inputDataAuth(String login, String password) {
        sberAuthPage.inputLogin(login, password);
    }

    @And("Нажать на кнопку Войти")
    public void clickButtonEnter() {
        sberAuthPage.clickEnter();
    }

    @Then("Проверить, что появилось сообщение об ошибке \"Неверный логин или пароль\"")
    public void checkAuthError() {
        String message = sberAuthPage.waitForAuthorizationError();
        Assertions.assertTrue(message.contains("Неверный логин или пароль"));
    }
}
