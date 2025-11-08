package sep23.Tables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Table4 {

	public static void main(String[] args) throws Throwable {
		// Write a script get collection of rows and collections all cells in rows by using for each
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://money.rediff.com/tools/forex");
		Thread.sleep(3000);
		//store table in webElment
		WebElement webtable = driver.findElement(By.className("dataTable"));
		//get collection of all rows
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		System.out.println("No of rows are:"+rows.size());
		//iterate all rows 
		for (WebElement eachrow : rows) {
			List<WebElement> cols = eachrow.findElements(By.tagName("td"));
			for (WebElement eachcell : cols) {
				System.out.print(eachcell.getText()+"\t");
			}
			System.out.println();
			
		}
		driver.quit();

	}

}
