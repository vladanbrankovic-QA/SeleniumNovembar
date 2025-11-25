package Base;

import Pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

public class Basetest {

    private static final Log log = LogFactory.getLog(Basetest.class);
    public WebDriver driver;

    public HomePage homePage;

    public PracticePage practicePage;

    public LoginPage loginPage;

    public ProfilePage profilePage;

    public LoginPageAfterInvalidCredentials loginPageAfterInvalidCredentials;

    @BeforeClass
    public void  setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        homePage = new HomePage(driver);
        practicePage = new PracticePage(driver);
        loginPage = new LoginPage(driver);
        profilePage = new ProfilePage(driver);
        loginPageAfterInvalidCredentials  = new LoginPageAfterInvalidCredentials(driver);
    }

}
