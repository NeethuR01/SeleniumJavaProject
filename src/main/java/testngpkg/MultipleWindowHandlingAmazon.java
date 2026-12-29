package testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultipleWindowHandlingAmazon {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws InterruptedException {
		
		String parentWindow=driver.getWindowHandle();
		
		Thread.sleep(10000);
		driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("phones");
		driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
		
		driver.findElement(By.xpath("//h2[contains(@aria-label,'Sponsored Ad - iPhone 18 Pro Max (512 GB) - Burgundy')]")).click();
		
		Set<String> windowDetails=driver.getWindowHandles();
		
		for(String tab:windowDetails) {
			if(!tab.equalsIgnoreCase(parentWindow)) {
				driver.switchTo().window(tab);
				
				driver.findElement(By.xpath("//*[@id=\"add-to-cart-button\"]")).click();
				Thread.sleep(5000);
				driver.findElement(By.xpath("//*[@id=\"attach-cart-info-content\"]/div/div[2]/div[2]/span/span/input")).click();
				
			}
		}
		
		driver.switchTo().window(parentWindow);
		WebElement helpLink=driver.findElement(By.xpath("//*[@id=\"navFooter\"]/div[1]/div/div[7]/ul/li[6]/a"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();",helpLink);
		helpLink.click();
		
	}

}
