package sep10.Select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Verify_items {

	public static void main(String[] args) throws Throwable {
		// write a script to verify your expected item print in list box or not
		String Expected_item = "baby";
		Boolean item_Exits = false;
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.ebay.com/");
		Thread.sleep(5000);
		//store List Box items in Select Class
		Select listbox = new Select(driver.findElement(By.id("gh-cat")));
		//get collection of all items in list box
		List<WebElement> option = listbox.getOptions();
		System.out.println("No of items in listBox:: "+option.size());
		for (WebElement each : option) {
			//get each item text
			String Actual_item = each.getText();
			Thread.sleep(5000);
			System.out.println(Actual_item);
			if(Actual_item.equalsIgnoreCase(Expected_item)) {
				item_Exits = true;
				break;
			}
		}
		//item Exits true are false
		if(item_Exits) {
			System.out.println("Item is present in listbox "+"TestPass " +Expected_item);
		}else {
			System.out.println("Item is not found in listbox "+"TestFail "+ Expected_item);
		}
		driver.quit();

	}

}
 