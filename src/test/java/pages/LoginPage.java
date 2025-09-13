package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginPage extends BaseTest {

    private By emailField = By.id("ap_email");
    private By continueBtn = By.id("continue");
    private By passwordField = By.id("ap_password");
    private By signInBtn = By.id("signInSubmit");

    public void login(String email, String password) {
    wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(emailField));
    driver.findElement(emailField).sendKeys(email);
    driver.findElement(continueBtn).click();
    wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(passwordField));
    driver.findElement(passwordField).sendKeys(password);
    driver.findElement(signInBtn).click();
    }
}
