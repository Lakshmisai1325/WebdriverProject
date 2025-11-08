package sep9.Select;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Handling_listbox1 {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver drr = new ChromeDriver();
		drr.manage().window().maximize();
		drr.manage().deleteAllCookies();
		drr.get("https://www.Facebook.com/r.php?entry_point=login");
		//store day,month,year list boxes into select class
		Select day = new Select(drr.findElement(By.id("day")));
		Select month = new Select(drr.findElement(By.id("month")));
		Select year = new Select(drr.findElement(By.id("year")));
		//verify anyone list box is single or Mulit selection
		boolean value = day.isMultiple();
		System.out.println(value);
		//select one item in all above list boxes using selectVisibleText method
		day.selectByVisibleText("13");
		Thread.sleep(5000);
		month.selectByVisibleText("Apr");
		Thread.sleep(5000);
		year.selectByVisibleText("2000");
		Thread.sleep(5000);
		drr.quit();

	}

}
