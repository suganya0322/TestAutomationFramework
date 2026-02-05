package com.planittesting.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.planittesting.util.BaseSteps;

public class ShopPage {

    private BaseSteps base;

    private By cartLink = By.xpath("//a[contains(text(),'Cart (')]");
    private  By totalLabel = By.cssSelector("strong.total");

    public ShopPage(WebDriver driver) {
        this.base = new BaseSteps(driver);
    }

    public void buyProduct(String product, int quantity) {
        By buyButton = By.xpath("//h4[text()='" + product + "']/../p/a[text()='Buy']");
        for (int i = 0; i < quantity; i++) {
            base.click(buyButton);
        }
    }

    public void goToCart() {
        base.click(cartLink);
    }

    public String getProductPrice(String product) {
        By priceLocator = By.xpath("//td[contains(text(),'" + product + "')]/../td[2]");
        return base.getText(priceLocator);
    }

    public String getProductSubtotal(String product) {
        By subtotalLocator = By.xpath("//td[contains(text(),'" + product + "')]/../td[4]");
        return base.getText(subtotalLocator);
    }

    public String getTotal() {
        String totalText = base.getText(totalLabel);
        return totalText.replace("Total: ", "").trim();
    }
}
