package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage
{

    private WebDriver driver;

    // locators -->POM
    @FindBy(linkText = "Form Authentication")
    private WebElement formAuthLink;

    //  constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // mothods
    public void clickFormAuth()
    {
        formAuthLink.click();
    }
}