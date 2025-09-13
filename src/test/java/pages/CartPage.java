package pages;

import base.BaseTest;
import org.openqa.selenium.By;

public class CartPage extends BaseTest {

    private By proceedToCheckoutBtn = By.name("proceedToRetailCheckout");

    public void proceedToCheckout() {
        driver.findElement(proceedToCheckoutBtn).click();
    }
}
