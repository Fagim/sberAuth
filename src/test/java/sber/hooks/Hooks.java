package sber.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import sber.config.DriverManager;

public class Hooks {
    @Before
    public void startBrowser() {
        DriverManager.getWebDriver();
    }

    @After
    public void stopBrowser() {
        DriverManager.quitWebDriver();
    }
}
