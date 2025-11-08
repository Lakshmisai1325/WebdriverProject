package sep23.Tables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Table3 {

	public static void main(String[] args) throws Throwable {
		//Write a script to get rows collection and get collection of cells from each row in a table
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://money.rediff.com/tools/forex");
		Thread.sleep(3000);
		//store a table into webElement
		WebElement table = driver.findElement(By.className("dataTable"));
		//get row collection
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		System.out.println("No of rows::"+rows.size());
		//iterate all rows
		for(int i=1;i<rows.size();i++) {
			//get collection of cells from each row
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			//iterate all cells
			for(int j=0;j<cols.size();j++) {
				String celldata = cols.get(j).getText()+"\t";
				System.out.print(celldata);
			}
			System.out.println(     );
		}

	}

}
