package testngpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatePickerCheck {
	WebDriver driver;

	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
	}

	@Test
	public void datePicking() throws Exception {
		Thread.sleep(3000);
		driver.findElement(By.id("datepicker1")).click();

		while (true) {
			String monthText = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText();
			if (monthText.contains("March")) {
				break;
			} else {
				driver.findElement(By.xpath("//span[text()='Next']")).click();
				
			}
		}
		
		List<WebElement> datelist=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		
	 for(WebElement dateElement:datelist) {
		 if(dateElement.getText().equals("5")){
			 dateElement.click();
		 }
	 }
	}

}
