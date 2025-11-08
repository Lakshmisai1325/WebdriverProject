package sep24.Tables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Handling_Table2 {

	public static void main(String[] args) throws Throwable{
		// Write a script for DOB
		String dob = "13-Apr-2000";
		String temp[] =dob.split("-");
		String date =temp[0];
		String month = temp[1];
		String year = temp[2];
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://flights.qedgetech.com/");
		Thread.sleep(3000);
		driver.findElement(By.partialLinkText("Regist")).click();
		driver.findElement(By.name("dob")).click();
		//select year from calendar
		new Select(driver.findElement(By.className("ui-datepicker-year"))).selectByVisibleText(year);
		Thread.sleep(2000);
		new Select(driver.findElement(By.className("ui-datepicker-month"))).selectByVisibleText(month);
		Thread.sleep(2000);
		WebElement table = driver.findElement(By.className("ui-datepicker-calendar"));
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		for (WebElement eachrow : rows) {
			List<WebElement> cols = eachrow.findElements(By.tagName("td"));
			for (WebElement eachcell : cols) {
				if(eachcell.getText().equals(date)){
					eachcell.click();
				}
			}
		}
		driver.quit();
		
		

	}

}
