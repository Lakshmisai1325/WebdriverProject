package sep25.Calender;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Calender1 {

	public static void main(String[] args) throws Throwable {
		// Write a script to handle calendar in jquery
		String dob = "13/April/2024";
		String temp[] =dob.split("/");
		String date = temp[0];
		String month = temp[1];
		String year = temp[2];
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://jqueryui.com/datepicker/");
		Thread.sleep(4000);
		driver.switchTo().frame(0);
		driver.findElement(By.id("datepicker")).click();
		//capture calendar year
		String calyear = driver.findElement(By.className("ui-datepicker-year")).getText();
		while(!calyear.equals(year)){
			//click previous button
			driver.findElement(By.xpath("(//span[contains(normalize-space(),'Prev')])[1]")).click();
			calyear = driver.findElement(By.className("ui-datepicker-year")).getText();
		}
		//capture month from calendar
		String calMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
		while (!calMonth.equalsIgnoreCase(month)) {
			//capture previous button
			driver.findElement(By.xpath("(//span[contains(normalize-space(),'Prev')])[1]")).click();
			calMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
			
		}
		WebElement webtable = driver.findElement(By.className("ui-datepicker-calendar"));
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		for (WebElement eachrow : rows) {
			List<WebElement> cols = eachrow.findElements(By.tagName("td"));
			for (WebElement eachcell : cols) {
				if(eachcell.getText().equals(date)) {
					eachcell.click();
				}
			}
		}
	}

}
