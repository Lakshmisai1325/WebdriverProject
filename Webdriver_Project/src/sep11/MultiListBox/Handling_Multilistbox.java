package sep11.MultiListBox;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Handling_Multilistbox {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("file:///D:/software%20Testing/Selenium%20Testing/Classroom%20Scripts/MultiListboxHtmlpage_lyst1757488609848.html");
		Thread.sleep(5000);
		Select dropdown = new Select(driver.findElement(By.name("multiSelection")));
		//select 0 to 10 items from drop down
		for(int i=0;i<=10;i++) {
			Thread.sleep(2000);
			dropdown.selectByIndex(i);
		}
		//get collection of items which are selected above
		List<WebElement> option = dropdown.getAllSelectedOptions();
		System.out.println(option.size());
		//print each item name which are selected above
		for (WebElement each : option) {
			System.out.println(each.getText());
		}
		driver.quit();
	}

}
