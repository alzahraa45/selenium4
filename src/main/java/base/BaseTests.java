package base;

import org.testng.annotations.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import page.HomePage;

import java.time.Duration;

public class BaseTests
{

    private WebDriver driver;
    private HomePage homePage;

    @BeforeClass
    public void setup()
    {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));


        homePage = new HomePage(driver);
        goHome();
    }

    private void goHome()
    {
        driver.get("https://the-internet.herokuapp.com/");
        homePage.clickFormAuth();
    }
}