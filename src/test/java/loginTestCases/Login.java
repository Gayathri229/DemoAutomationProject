package loginTestCases;

import java.io.FileInputStream;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class Login {

	WebDriver driver;
	String[][] data = null;
	
	@DataProvider(name="loginData")
	public String[][] loginDataProvider() throws BiffException, IOException {
		data = getExcelData();
		return data;
	}
	
	public String[][] getExcelData() throws BiffException, IOException {
		FileInputStream excel = new FileInputStream("C:\\Users\\gayat\\Desktop\\LoginData.xls");
		Workbook workBook = Workbook.getWorkbook(excel);
		Sheet sheet = workBook.getSheet(0);
		int rowCount = sheet.getRows();
		int columnCount = sheet.getColumns();
		String[][] testData = new String[rowCount-1][columnCount]; 
		
		for(int i=1;i<rowCount;i++) {
			for(int j=0;j<columnCount;j++) {
				if(!sheet.getCell(j,i).getContents().trim().isEmpty()) {
					System.out.println("Data" + i + " " + j + " " + sheet.getCell(j,i).getContents());
					testData[i-1][j] = sheet.getCell(j,i).getContents();
				}
					
			}
		}
		
		return testData;
		
	}
	
	@BeforeTest
	public void openBrowser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
	}
	
	@AfterTest
	public void closeBrowser() {
		driver.quit();
	}
	
	@Test(dataProvider = "loginData")
	public void loginWithBothCorrect(String uName, String pword) {
		driver.get("https://www.saucedemo.com/");
		
		WebElement userName = driver.findElement(By.id("user-name"));
		userName.sendKeys(uName);
		
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys(pword);
		
		WebElement loginButton = driver.findElement(By.id("login-button"));
		loginButton.click();
		
		
	}
}
