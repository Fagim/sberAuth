package sber.tests;


import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/sberauth.feature")
@ConfigurationParameter(key = "cucumber.glue", value = "sber.tests,sber.hooks")
@ConfigurationParameter(key = "cucumber.plugin", value = "io.qameta.allure.cucumber8jvm.AllureCucumber8Jvm, pretty, " + "html:target/cucumber-reports/cucumber.html")
public class CucumberRunner {
}
