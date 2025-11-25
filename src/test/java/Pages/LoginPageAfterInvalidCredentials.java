package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPageAfterInvalidCredentials {

    WebDriver driver;

    WebElement errorMessage;

    public LoginPageAfterInvalidCredentials(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getErrorMessage() {
        return driver.findElement(By.id("error"));
    }
}
