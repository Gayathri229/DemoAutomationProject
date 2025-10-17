package loginTestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import PageObjects.LoginPageObject;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTestCasePageFactory {

	@Test
	public void loginWithBothCorrect() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		
		PageFactory.initElements(driver, LoginPageObject.class); // this will find all the webElements in the mentioned class using the given driver
		
		LoginPageObject.userName.sendKeys("standard_user");
		
		LoginPageObject.password.sendKeys("secret_sauce");
		
		LoginPageObject.loginButton.click();
		
		
//		WebElement userName = driver.findElement(By.id("user-name"));
//		userName.sendKeys(uName);
		
//		WebElement password = driver.findElement(By.id("password"));
//		password.sendKeys(pword);
//		
//		WebElement loginButton = driver.findElement(By.id("login-button"));
//		loginButton.click();
		driver.quit();
		
	}
}
