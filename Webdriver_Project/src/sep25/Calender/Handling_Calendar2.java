package sep25.Calender;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Calendar2 {

	public static void main(String[] args) throws Throwable {
		//write a script of calendar in flight application
		String doj = "23/April/2027";
		String temp[] =doj.split("/");
		String date = temp[0];
		String month = temp[1];
		String year = temp[2];
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://flights.qedgetech.com/");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//input[@placeholder='Email ID']")).sendKeys("advitha12@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("sharama123");
		driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='search-date']")).click();
		//capture year in calendar
		String calyear = driver.findElement(By.className("ui-datepicker-year")).getText();
		while (!calyear.equals(year)) {
			driver.findElement(By.xpath("(//span[contains(normalize-space(),'Next')])[1]")).click();
			calyear = driver.findElement(By.className("ui-datepicker-year")).getText();
		}
		//capture month in calendar
		String calMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
		while (!calMonth.equalsIgnoreCase(month)) {
			driver.findElement(By.xpath("(//span[contains(normalize-space(),'Next')])[1]")).click();
			calMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
		}
		WebElement table = driver.findElement(By.className("ui-datepicker-calendar"));
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		for (WebElement eachrow : rows) {
			List<WebElement> cols = eachrow.findElements(By.tagName("td"));
			for (WebElement eachcell : cols) {
				if(eachcell.getText().equals(date)) {
					eachcell.click();
				}
			}
		}
		driver.quit();
	}

}
