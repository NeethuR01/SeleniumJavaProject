package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultipleWindowHandlerThree {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("http://demo.guru99.com/popup.php");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("http://www.ebay.com");
		System.out.println("Title :"+driver.getTitle());
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("http://www.facebook.com");
		System.out.println("Title :"+driver.getTitle());
		
		 ArrayList<String> li=new ArrayList<>(driver.getWindowHandles());
		 driver.switchTo().window(li.get(1));
	}

}
