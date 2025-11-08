package sep20.Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Using_Xpath {

	public static void main(String[] args) throws Throwable {
		// Write a script using X path 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://flights.qedgetech.com/");
		driver.findElement(By.xpath("//a[contains(@href,'https://flights.qedgetech.com/register.html')]")).click();
		driver.findElement(By.xpath("//input[@name='name']")).sendKeys("LillyAdames");
		driver.findElement(By.xpath("//input[@id='contact']")).sendKeys("6378445677");
		driver.findElement(By.xpath("//input[contains(@type,'email')]")).sendKeys("lillyadames12@gmail.com");
		driver.findElement(By.xpath("//input[contains(@type,'word')]")).sendKeys("lilly@12");
		new Select(driver.findElement(By.xpath("//select[contains(@class,'form')]"))).selectByIndex(2);
		driver.findElement(By.xpath("//input[contains(@id,'popupDatepicker')]")).sendKeys("18-09-1994");
		driver.findElement(By.xpath("//*[contains(@type,'checkbox')]")).click();
		driver.findElement(By.xpath("//input[contains(@name,'submit')]")).click();
		Thread.sleep(3000);
		driver.quit();
		

	}

}
