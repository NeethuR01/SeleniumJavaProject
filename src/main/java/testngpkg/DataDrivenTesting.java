package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utils.ExcelUtils;

public class DataDrivenTesting {

	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");

	}

	@DataProvider(name = "loginData")
	public Object[][] getData() throws Exception {
		String path = "C:\\Users\\Lenovo\\eclipse-NewWorkspace\\Selenium\\testData\\testData.xlsx";
		return ExcelUtils.getCellDaa(path, "sheet1");
	}

	@Test(dataProvider = "loginData")
	public void loginTest(String userName, String password) {

		driver.findElement(By.id("ulogin")).clear();
		driver.findElement(By.id("ulogin")).sendKeys(userName);
		driver.findElement(By.id("upass")).clear();
		driver.findElement(By.id("upass")).sendKeys(password);
		driver.findElement(By.id("sub_logbtn")).click();

		System.out.println("Executed for : " + userName);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("myhome"));
	}
}
