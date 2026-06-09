package PageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
//pagefactory without annotations supports only for Loactors id and Name
public class PFwithoutannotations {
    public static WebElement username;
    public static WebElement password;
    public static WebElement submit;
    @Test
	public void PageFactory() {
		WebDriverManager.chromedriver().browserVersion("147").setup();
		ChromeDriver obj=new ChromeDriver();
		obj.get("https://practicetestautomation.com/practice-test-login/");
		org.openqa.selenium.support.PageFactory.initElements(obj, PFwithoutannotations.class);
		username.sendKeys("student");
		password.sendKeys("Password123");
		submit.click();
		
		
	}

}
