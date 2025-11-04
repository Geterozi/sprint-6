package org.example.steps;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Steps {

    private final WebDriver webDriver;

    public Steps (WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public Steps open(String url) {
        webDriver.get(url);
        return this;
    }

    public Steps click(By element) {
        ((JavascriptExecutor)webDriver).executeScript("arguments[0].scrollIntoView();", webDriver.findElement(element));
        webDriver.findElement(element).click();
        return this;
    }

    public Steps clickFirstChild(By element) {
        webDriver.findElement(element)
                .findElement(By.xpath("./*[1]"))
                .click();
        return this;
    }

    public Steps inputTextField(By element, String text) {
        webDriver.findElement(element).sendKeys(text);
        return this;
    }

    public boolean isShown(By element) {
        return !webDriver.findElements(element).isEmpty();
    }

    public boolean assertEqualsStrings(String text, By element) {
        return webDriver.findElement(element).getText().equals(text);
    }

    public boolean assertEqualsStrings(String text1, String text2) {
        return text1.equals(text2);
    }

    public String getCurrentUrl() {
        return webDriver.getCurrentUrl();
    }

    public void switchToWindow(int numberWindow) {
        String handle = webDriver.getWindowHandles().toArray()[numberWindow]
                .toString();
        webDriver.switchTo().window(handle);
    }

    public void waitUntilVisible (By element) {
        new WebDriverWait(webDriver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOfElementLocated(element));
    }
}