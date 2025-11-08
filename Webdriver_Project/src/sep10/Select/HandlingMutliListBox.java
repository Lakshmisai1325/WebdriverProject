package sep10.Select;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingMutliListBox {

	public static void main(String[] args) throws Throwable {
		//write a script to verify Multi list box
		WebDriver drr = new ChromeDriver();
		drr.manage().window().maximize();
		drr.manage().deleteAllCookies();
		drr.get("file:///D:/software%20Testing/Selenium%20Testing/Classroom%20Scripts/MultiListboxHtmlpage_lyst1757488609848.html");
		Thread.sleep(5000);
		Select dropdown = new Select(drr.findElement(By.name("multiSelection")));
		//verify list box is single or multi selection
		boolean value = dropdown.isMultiple();
		System.out.println(value);
		//select 0 to 8 items
		for(int i=0;i<8;i++) {
			Thread.sleep(2000);
			//select 0 to 8 items using select method
			dropdown.selectByIndex(i);
		}
		//deSelect from selection
		dropdown.deselectByVisibleText("White");
		Thread.sleep(3000);
		dropdown.deselectByIndex(6);
		Thread.sleep(3000);
		dropdown.deselectAll();
		Thread.sleep(3000);
		drr.quit();
																																																																																														

	}

}
