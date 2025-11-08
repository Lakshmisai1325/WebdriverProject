package sep9.Select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Handling_listbox4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver drr = new ChromeDriver();
		drr.manage().window().maximize();
		drr.manage().deleteAllCookies();
		drr.get("https://www.ebay.com/");
		//store list boxes into select class
		Select listbox = new Select(drr.findElement(By.id("gh-cat")));
		//get collection of all options in list box
		List<WebElement> ele = listbox.getOptions();
		System.out.println("List of all items: "+ ele.size());
		for (WebElement each : ele) {
			System.out.println(each.getText());
		}
		drr.quit();
	}

}
