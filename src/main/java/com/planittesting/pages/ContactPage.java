package com.planittesting.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.planittesting.util.BaseSteps;

public class ContactPage {
    private BaseSteps base;
    private By submitButton = By.xpath("//a[text()='Submit']");
    private By forename = By.id("forename");
    private By email = By.id("email");
    private By message = By.id("message");
    private By forenameError = By.id("forename-err");
    private By emailError = By.id("email-err");
    private By messageError = By.id("message-err");
    private By successMsg = By.className("alert-success");

    public ContactPage(WebDriver driver) {
        this.base = new BaseSteps(driver);
    }

    public void clickSubmit() {
        base.click(submitButton);
    }

    public boolean isForenameErrorDisplayed() {
        return base.isDisplayed(forenameError);
    }

    public boolean isEmailErrorDisplayed() {
        return base.isDisplayed(emailError);
    }

    public boolean isMessageErrorDisplayed() {
        return base.isDisplayed(messageError);
    }

    public void fillMandatoryFields(String name, String mail, String msg) {
        base.type(forename, name);
        base.type(email, mail);
        base.type(message, msg);
    }

    public boolean isSuccessMessageDisplayed() {
        return base.isDisplayed(successMsg);
    }

    public boolean isForenameErrorGone() {
        return base.isNotDisplayed(forenameError);
    }
    public boolean isEmailErrorGone() {
        return base.isNotDisplayed(emailError);
    }
    public boolean isMessageErrorGone() {
        return base.isNotDisplayed(messageError);
    }
}
