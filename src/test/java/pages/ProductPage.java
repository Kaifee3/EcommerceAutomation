package pages;

import base.BaseTest;
import org.openqa.selenium.By;

public class ProductPage extends BaseTest {

    private By addToCartBtn = By.id("add-to-cart-button");

    public void addToCart() {
        driver.findElement(addToCartBtn).click();
    }
}
