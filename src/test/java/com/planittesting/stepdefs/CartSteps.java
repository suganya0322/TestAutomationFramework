package com.planittesting.stepdefs;

import org.junit.Assert;

import com.planittesting.pages.HomePage;
import com.planittesting.pages.ShopPage;
import com.planittesting.util.BaseSteps;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class CartSteps {
    private HomePage homePage = new HomePage(Hooks.driver);
    private ShopPage shopPage = new ShopPage(Hooks.driver);
    private BaseSteps baseSteps = new BaseSteps(Hooks.driver);

    private String product1, product2, product3;
    private int qty1, qty2, qty3;


    private Scenario scenario;
    @Before
    public void beforeScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    @Given("I am on the home page")
    public void i_am_on_the_home_page() {
        homePage.goTo();
    }

    @When("I buy {int} {string}, {int} {string}, and {int} {string}")
    public void i_buy_products(int qty1, String product1, int qty2, String product2, int qty3, String product3) {
        this.qty1 = qty1;
        this.product1 = product1;
        this.qty2 = qty2;
        this.product2 = product2;
        this.qty3 = qty3;
        this.product3 = product3;
        homePage.clickShop();
        shopPage.buyProduct(product1, qty1);
        shopPage.buyProduct(product2, qty2);
        shopPage.buyProduct(product3, qty3);
        baseSteps.attachScreenshotToScenario("after_buy_products.png", scenario);
    }

    @When("I go to the cart page")
    public void i_go_to_the_cart_page() {
        shopPage.goToCart();
        baseSteps.attachScreenshotToScenario("after_go_to_cart.png", scenario);
    }

    @Then("the subtotal for each product should be correct")
    public void the_subtotal_for_each_product_should_be_correct() {
        assertSubtotal(product1, qty1);
        assertSubtotal(product2, qty2);
        assertSubtotal(product3, qty3);
        baseSteps.attachScreenshotToScenario("after_subtotal_assertion.png", scenario);
    }

    @Then("the price for each product should be correct")
    public void the_price_for_each_product_should_be_correct() {
        assertPrice(product1,qty1);
        assertPrice(product2,qty2);
        assertPrice(product3,qty3);
        baseSteps.attachScreenshotToScenario("after_price_assertion.png", scenario);
    }

    @Then("the total should be the sum of the subtotals")
    public void the_total_should_be_the_sum_of_the_subtotals() {
        double subtotal1 = parse(shopPage.getProductSubtotal(product1));
        double subtotal2 = parse(shopPage.getProductSubtotal(product2));
        double subtotal3 = parse(shopPage.getProductSubtotal(product3));
        double expectedTotal = subtotal1 + subtotal2 + subtotal3;
        double actualTotal = parse(shopPage.getTotal());
        Assert.assertEquals(expectedTotal, actualTotal, 0.01);
        baseSteps.attachScreenshotToScenario("after_total_assertion.png", scenario);
    }

    private void assertSubtotal(String product, int qty) {
        double price = parse(shopPage.getProductPrice(product));
        double subtotal = parse(shopPage.getProductSubtotal(product));
        Assert.assertEquals(price * qty, subtotal, 0.01);
    }

    private void assertPrice(String product, int qty) {
        double price = parse(shopPage.getProductPrice(product));
        double subtotal = parse(shopPage.getProductSubtotal(product));
        Assert.assertEquals( subtotal/qty , price, 0.01);
    }

    private double parse(String priceText) {
        return Double.parseDouble(priceText.replace("$", "").trim());
    }
}
