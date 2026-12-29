package testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultipleTabHandling {
WebDriver driver;

	@BeforeTest
	public void beforeTest() {
		driver=new ChromeDriver();
		driver.get("http://demo.guru99.com/popup.php");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		
		String parentWindow=driver.getWindowHandle();
		driver.findElement(By.xpath("//a[text()='Click Here']")).click();
		
		Set<String> windowDetails=driver.getWindowHandles();
		
		for(String tab:windowDetails) {
			if(!tab.equalsIgnoreCase(parentWindow)) {
				driver.switchTo().window(tab);
				driver.findElement(By.xpath("//input[@name='emailid']")).sendKeys("abc@gmail.com");
				driver.close();
			}
		}
		
		driver.switchTo().window(parentWindow);
		
		
	}
}
