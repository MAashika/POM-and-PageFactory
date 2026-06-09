package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPageFactory1 {
    @FindBy(id = "username")
	public  static WebElement Username;
    @FindBy(xpath = "/html/body/div[1]/div/div/div/div[1]/div[2]/div[2]/form/div[2]/div/input")
	public static WebElement Password;
    @FindBy(xpath = "/html/body/div[1]/div/div/div/div[1]/div[2]/div[2]/form/div[3]/button")
	public static WebElement SubmitButton;

	
}
