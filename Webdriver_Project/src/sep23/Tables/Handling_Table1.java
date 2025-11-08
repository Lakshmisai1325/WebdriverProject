package sep23.Tables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Table1 {

	public static void main(String[] args) throws Throwable {
		//Write a script to fetch specific row cell data in a table
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://money.rediff.com/tools/forex");
		Thread.sleep(4000);
		String cname = driver.findElement(By.xpath("//table[@class='dataTable']//tbody/tr[6]/td[1]")).getText();
		String crate = driver.findElement(By.xpath("//table[@class='dataTable']//tbody/tr[6]/td[2]")).getText();
		System.out.println(cname +"             "+crate);
		driver.quit();
	}

}
