package com.planittesting.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import  org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.Scenario;

public class BaseSteps {

    private WebDriver driver;
    private int timeout;
    private int shortTimeout;

    public BaseSteps(WebDriver driver) {
        this.driver = driver;
        this.timeout = Integer.parseInt(TestProperties.get("timeout.seconds"));
        this.shortTimeout = 5;
        implicitlyWait(timeout);
    }

    private void implicitlyWait(int timeoutSeconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeoutSeconds));
    }

    public void navigateTo(String url) {
        driver.get(url);
    }

    public void click(By locator) {
        waitForElement(locator).click();
    }

    public void type(By locator, String text) {
        WebElement element = waitForElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    public boolean isDisplayed(By locator) {
        try {
            return waitForElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getText(By locator) {
        return waitForElement(locator).getText();
    }

    public String getValue(By locator) {
        return waitForElement(locator).getAttribute("value");
    }

    public boolean isNotDisplayed(By locator) {
        implicitlyWait(shortTimeout);
        try {
            WebElement el = driver.findElement(locator);
            boolean notDisplayed = !el.isDisplayed();
            return notDisplayed;
        } catch (NoSuchElementException e) {
            return true; 
        } finally {
            implicitlyWait(timeout);
        }
    }

    public java.util.List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }



    private WebElement waitForElement(By locator) {
        return new WebDriverWait(driver, java.time.Duration.ofSeconds(timeout))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public void attachScreenshotToScenario(String fileName, Scenario scenario) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            byte[] fileContent = Files.readAllBytes(src.toPath());
            scenario.attach(fileContent, "image/png", fileName);
        } catch (IOException e) {
            System.err.println("Failed to attach screenshot: " + e.getMessage());
        }
    }
}
