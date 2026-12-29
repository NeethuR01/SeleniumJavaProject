package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class IFrameHandling {

	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
	}
	
	@Test
	public void iFrameTest() throws InterruptedException {
		Thread.sleep(3000);
		//By iframe=By.name("SingleFrame");
		//driver.switchTo().frame(driver.findElement(iframe));
		driver.switchTo().frame("SingleFrame");
		By txtInput=By.xpath("/html/body/section/div/div/div/input");
		driver.findElement(txtInput).sendKeys("Welcome");
		//driver.switchTo().defaultContent(); -- to switch to main
		//driver.switchTo().parentFrame(); --to switch to parent
		
	}
}
