package sep9.Select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Handling_listbox3 {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
	/*	WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(5000);
		//store list box into select class
		Select listbox = new Select( driver.findElement(By.id("day")));
		//get collection of All options in listbox
		List<WebElement> ele = listbox.getOptions();
		System.out.println("No of items:" +ele.size());
		for (WebElement each : ele) {
			System.out.println(each.getText());
		}
		driver.quit();  */
	
		//writing a script that collection of months
	/*	WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(5000);
		Select monthList = new Select(driver.findElement(By.id("month")));
		List<WebElement> month = monthList.getOptions();
		System.out.println("No of items in month: "+ month.size());
		for (WebElement Element : month) {
			System.out.println(Element.getText());
		}
		driver.quit();  */
		
		
		// write a script that collection of all years
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(5000);
		Select yearList = new Select(driver.findElement(By.id("year")));
		List<WebElement> year = yearList.getOptions();
		System.out.println("List Of All years: "+year.size());
		for (WebElement each : year) {
			System.out.println(each.getText());
		}
		driver.quit();
		
	}

}
