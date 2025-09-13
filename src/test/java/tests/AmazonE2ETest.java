package tests;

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
        
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(
            org.openqa.selenium.By.id("nav-link-accountList")));
        driver.findElement(org.openqa.selenium.By.id("nav-link-accountList")).click();
        
        try {
            org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
            java.io.File src = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
            java.nio.file.Files.copy(src.toPath(), java.nio.file.Paths.get("target/login_page_screenshot.png"), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            System.out.println("Screenshot failed: " + e.getMessage());
        }
        LoginPage login = new LoginPage();
        login.login("your_email_here", "your_password_here");

        
        SearchPage search = new SearchPage();
        search.searchProduct("iPhone 14");
        search.selectFirstProduct();

        
        ProductPage product = new ProductPage();
        product.addToCart();

        
        CartPage cart = new CartPage();
        cart.proceedToCheckout();

        
        PaymentPage payment = new PaymentPage();
        payment.enterPaymentDetails("4111111111111111", "Test User", "12", "2026");

        
        Assert.assertTrue(payment.verifyOTPPage(), "Failed: OTP page not reached.");
    }

    @AfterTest
    public void tearDownTest() {
        tearDown();
    }
}
