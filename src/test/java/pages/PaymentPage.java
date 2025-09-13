package pages;

import base.BaseTest;
import org.openqa.selenium.By;

public class PaymentPage extends BaseTest {

    private By selectCardPayment = By.name("ppw-instrumentRowSelection");
    private By cardNumberField = By.name("addCreditCardNumber");
    private By cardHolderName = By.name("ppw-accountHolderName");
    private By expMonth = By.name("ppw-expirationDate_month");
    private By expYear = By.name("ppw-expirationDate_year");
    private By addCardBtn = By.name("ppw-widgetEvent:AddCreditCardEvent");
    private By otpPageHeading = By.tagName("h1");

    public void enterPaymentDetails(String cardNumber, String holderName, String month, String year) {
        driver.findElement(selectCardPayment).click();
        driver.findElement(cardNumberField).sendKeys(cardNumber);
        driver.findElement(cardHolderName).sendKeys(holderName);
        driver.findElement(expMonth).sendKeys(month);
        driver.findElement(expYear).sendKeys(year);
        driver.findElement(addCardBtn).click();
    }

    public boolean verifyOTPPage() {
        String heading = driver.findElement(otpPageHeading).getText();
        return heading.contains("Enter OTP") || heading.contains("Verify");
    }
}
