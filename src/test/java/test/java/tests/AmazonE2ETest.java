package test.java.test.java.tests;

import base.BaseTest;
import pages.*;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonE2ETest extends BaseTest {

    @BeforeTest
    public void setUpTest() {
        setUp();
        driver.get("https://www.amazon.in/");
    }

    @Test
    public void testAmazonPurchaseFlow() {
        // Login
        LoginPage login = new LoginPage();
        login.login("your_email_here", "your_password_here");

        // Search product
        SearchPage search = new SearchPage();
        search.searchProduct("iPhone 14");
        search.selectFirstProduct();

        // Add to cart
        ProductPage product = new ProductPage();
        product.addToCart();

        // Proceed to checkout
        CartPage cart = new CartPage();
        cart.proceedToCheckout();

        // Enter payment details
        PaymentPage payment = new PaymentPage();
        payment.enterPaymentDetails("4111111111111111", "Test User", "12", "2026");

        // Validate OTP page
        Assert.assertTrue(payment.verifyOTPPage(), "Failed: OTP page not reached.");
    }

    @AfterTest
    public void tearDownTest() {
        tearDown();
    }
}
