package Tests;

import Base.Basetest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends Basetest {




    @BeforeMethod
    public void pageSetUp () {
        driver.navigate().to("https://practicetestautomation.com/");
        homePage.clickOnPracticeButton();
        practicePage.clickOnTestLoginPageButton();
    }

    @Test
    public void userCanLogIn() {
        String validUsername = "student";
        String validPassword = "Password123";
        loginPage.inputUsername(validUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickSubmitButton();
        Assert.assertTrue(profilePage.getLogOutButton().isDisplayed());
    }

    @Test
    public void userCantLogInWithInvalidUsername() throws InterruptedException {
        String invalidUsername = "invalidUsername";
        String validPassword = "Password123";
        loginPage.inputUsername(invalidUsername);
        loginPage.inputPassword(validPassword);
        loginPage.clickSubmitButton();
        Thread.sleep(2000);
        Assert.assertEquals(loginPageAfterInvalidCredentials.getErrorMessage().getText(), "Your username is invalid!");
    }

}
