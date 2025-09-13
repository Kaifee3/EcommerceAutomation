package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class SearchPage extends BaseTest {

    private By searchBox = By.id("twotabsearchtextbox");
    private By firstProduct = By.cssSelector("div.s-main-slot div[data-component-type='s-search-result'] h2 a");

    public void searchProduct(String product) {
        WebElement searchInput = driver.findElement(searchBox);
        searchInput.sendKeys(product);
        searchInput.sendKeys(Keys.ENTER);
    }

    public void selectFirstProduct() {
        driver.findElement(firstProduct).click();

        
        for (String winHandle : driver.getWindowHandles()) {
            driver.switchTo().window(winHandle);
        }
    }
}
