package sep22.Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Following_Xpath {

	public static void main(String[] args) throws Throwable {
		// Write script by using Following X path 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://facebook.com");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[contains(.,'Create new account')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//form[@name='reg']//following::input[2]")).sendKeys("Wednesday");
		driver.findElement(By.xpath("//form[@name='reg']//following::input[3]")).sendKeys("Adames");
		new Select(driver.findElement(By.xpath("//form[@name='reg']//following::select[1]"))).selectByVisibleText("16");
		new Select(driver.findElement(By.xpath("//form[@name='reg']//following::select[2]"))).selectByIndex(4);
		new Select(driver.findElement(By.xpath("//form[@name='reg']//following::select[3]"))).selectByVisibleText("1995");
		driver.findElement(By.xpath("//form[@name='reg']//following::input[6]")).click();
		driver.findElement(By.xpath("//form[@name='reg']//following::input[10]")).sendKeys("adames123@gmail.com");
		driver.findElement(By.xpath("//form[@name='reg']//following::input[12]")).sendKeys("Adames#23");
		driver.findElement(By.xpath("//form[@name='reg']//following::button[1]")).click();
		Thread.sleep(2000);
		driver.quit();
		
	}

}
