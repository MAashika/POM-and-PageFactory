package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

	public static WebElement Username(WebDriver obj) {
		return obj.findElement(By.id("username"));
		
	}
	public static WebElement Password(WebDriver obj) {
		return obj.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/div[2]/div[2]/form/div[2]/div/input"));

	}
	public static WebElement SubmitButton(WebDriver obj) {
		return obj.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/div[2]/div[2]/form/div[3]/button"));

	}

}
