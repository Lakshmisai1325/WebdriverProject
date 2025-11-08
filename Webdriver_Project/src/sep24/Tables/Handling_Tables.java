package sep24.Tables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Tables {

	public static void main(String[] args) throws Throwable {
		String Exp_country = "UK";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.w3schools.com/html/html_tables.asp");
		Thread.sleep(5000);
		WebElement table = driver.findElement(By.id("customers"));
		//count no of rows
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		System.out.println("No of rows are::"+rows.size());
		for(int i=1;i<rows.size();i++) {
			//count no of cells in each row
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			for(int j=0;j<cols.size();j++) {
				String celldata = cols.get(j).getText();
				System.out.print(celldata+"\t");
				if(celldata.equalsIgnoreCase(Exp_country)) {
					System.out.println(Exp_country+"     "+"Row No. "+"     "+"Column No. "+(j+1));
					break;
				}
			}
			System.out.println(  );
		}
		driver.quit();

	}

}
