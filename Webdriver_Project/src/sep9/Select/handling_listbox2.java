package sep9.Select;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class handling_listbox2 {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver dr = new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().deleteAllCookies();
		dr.get("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(5000);
		//store day,month,year list boxes into select class
		Select daylist = new Select(dr.findElement(By.id("day")));
		Select monthlist = new Select(dr.findElement(By.id("month")));
		Select yearlist = new Select(dr.findElement(By.id("year")));
		//select item in above three list boxes using seleectByindex method
		daylist.selectByIndex(12);
		System.out.println(daylist.getFirstSelectedOption().getText());
		Thread.sleep(5000);
		monthlist.selectByIndex(5);
		System.out.println(monthlist.getFirstSelectedOption().getText());
		Thread.sleep(5000);
		yearlist.selectByIndex(70);
		System.out.println(yearlist.getFirstSelectedOption().getText());
		Thread.sleep(5000);
		dr.quit();

	}

}
