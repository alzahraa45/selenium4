package login;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import org.openqa.selenium.WebDriver;
import page.HomePage;
import page.LoginPage;

import java.time.Duration;

public class LoginTest {

    private LoginPage loginPage;
    private HomePage homePage;
    private WebDriver driver;
    String username = "tomsmith";
    String password = "SuperSecretPassword!";

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
    }

    @Test
    public void loginForm() {
        driver.get("https://the-internet.herokuapp.com/");
        homePage.clickFormAuth();

        // Method chaining
        loginPage.enterUsername(username)
                .enterPassword(password)
                .clickLogin();
    }
}