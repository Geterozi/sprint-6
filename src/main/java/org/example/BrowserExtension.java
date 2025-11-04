package org.example;

import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class BrowserExtension implements BeforeEachCallback, AfterEachCallback {

    private WebDriver webDriver;
    @Override
    public void beforeEach(ExtensionContext context) {
        webDriver = new ChromeDriver();
        //webDriver = new FirefoxDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
    }

    @Override
    public void afterEach(ExtensionContext context) {
        webDriver.quit();
    }

    public WebDriver getWebDriver() {
        return webDriver;
    }
}
