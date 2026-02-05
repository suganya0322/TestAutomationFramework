package com.planittesting.stepdefs;

import org.junit.Assert;

import com.github.javafaker.Faker;
import com.planittesting.pages.ContactPage;
import com.planittesting.pages.HomePage;
import com.planittesting.util.BaseSteps;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ContactSteps {

    private HomePage homePage = new HomePage(Hooks.driver);
    private ContactPage contactPage = new ContactPage(Hooks.driver);
    private BaseSteps baseSteps = new BaseSteps(Hooks.driver);

    private Scenario scenario;

    @Before
    public void beforeScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    @When("I navigate to the contact page")
    public void i_navigate_to_the_contact_page() {
        homePage.clickContact();
    }

    @When("I click the submit button")
    public void i_click_the_submit_button() {
        contactPage.clickSubmit();
        baseSteps.attachScreenshotToScenario("after_submit_click.png", scenario);
    }

    @Then("I should see error messages for all mandatory fields")
    public void i_should_see_error_messages_for_all_mandatory_fields() {
        Assert.assertTrue(contactPage.isForenameErrorDisplayed());
        Assert.assertTrue(contactPage.isEmailErrorDisplayed());
        Assert.assertTrue(contactPage.isMessageErrorDisplayed());
    }

    @When("I fill in all mandatory contact fields")
    public void i_fill_in_all_mandatory_contact_fields() {
        Faker faker = new Faker();
        String name = faker.name().fullName();
        String email = faker.internet().emailAddress();
        String message = faker.expression("Hello, this is a test message for the contact form.");
        contactPage.fillMandatoryFields(name, email, message);
        baseSteps.attachScreenshotToScenario("after_fill_mandatory_fields.png", scenario);
    }

    @Then("the error messages should disappear")
    public void the_error_messages_should_disappear() {
        Assert.assertTrue(contactPage.isForenameErrorGone());
        Assert.assertTrue(contactPage.isEmailErrorGone());
        Assert.assertTrue(contactPage.isMessageErrorGone());
    }

    @Then("I should see a successful submission message")
    public void i_should_see_a_successful_submission_message() {
        Assert.assertTrue(contactPage.isSuccessMessageDisplayed());
    }
}
