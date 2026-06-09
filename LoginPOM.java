package LoginTestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import PageObjectModel.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginPOM {
    @Test
	public void Login() {
    	WebDriverManager.chromedriver().browserVersion("147").setup();
    	ChromeDriver obj=new ChromeDriver();
    	obj.get("https://dev.inteltechvisionpos.com/administrator/login");
		
		LoginPage.Username(obj).sendKeys("admin");
		LoginPage.Password(obj).sendKeys("admin123");
		LoginPage.SubmitButton(obj).click();
    	
		
	}

}
