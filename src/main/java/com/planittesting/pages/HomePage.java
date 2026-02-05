package com.planittesting.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.planittesting.recovery.TestException;
import com.planittesting.util.BaseSteps;
import com.planittesting.util.TestProperties;

public class HomePage {
    private BaseSteps base;
    private By contactLink = By.xpath("//a[text()='Contact']");
    private By shopLink = By.xpath("//a[text()='Shop']");

    public HomePage(WebDriver driver) {
        this.base = new BaseSteps(driver);
    }

    public void goTo() throws TestException {
        String url = TestProperties.get("app.url");
        base.navigateTo(url);
    }

    public void clickContact() {
        base.click(contactLink);
    }

    public void clickShop() {
        base.click(shopLink);
    }
}

