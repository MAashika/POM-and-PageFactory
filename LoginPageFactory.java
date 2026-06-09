package LoginTestCases;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import PageObjectModel.LoginPage;
import PageObjectModel.LoginPageFactory1;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginPageFactory {

	@Test
	public void Login() {
    	WebDriverManager.chromedriver().browserVersion("147").setup();
    	ChromeDriver obj=new ChromeDriver();
    	obj.get("https://dev.inteltechvisionpos.com/administrator/login");
		PageFactory.initElements(obj, LoginPageFactory1.class);
		LoginPageFactory1.Username.sendKeys("admin");
		LoginPageFactory1.Password.sendKeys("admin123");
		LoginPageFactory1.SubmitButton.click();
    	
		
	}

}
