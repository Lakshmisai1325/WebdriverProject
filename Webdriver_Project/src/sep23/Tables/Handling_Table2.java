package sep23.Tables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Table2 {

	public static void main(String[] args) throws Throwable {
		// Write a script to get a collection of all row in cell in table
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://money.rediff.com/tools/forex");
		Thread.sleep(3000);
		//store the table into WebElement
		WebElement webtable = driver.findElement(By.className("dataTable"));
		//get collection of all rows
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		int row = rows.size()-1;
		System.out.println("No of rows:: "+row);
		List<WebElement> cols = rows.get(10).findElements(By.tagName("td"));
		String cname = cols.get(0).getText();
		String crate = cols.get(1).getText();
		System.out.println(cname +"         "+crate);
		Thread.sleep(2000);
		driver.quit();

	}

}
