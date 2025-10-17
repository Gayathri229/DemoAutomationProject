package loginTestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginWithoutFindBy {
	
	public static WebElement username; //dummy names used here
	public static WebElement password;
	public static WebElement loginbutton;

	@Test
	public void login() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		
		PageFactory.initElements(driver, LoginWithoutFindBy.class);
		username.sendKeys("");
		password.sendKeys("");
		loginbutton.click();
		
		
	}
}
