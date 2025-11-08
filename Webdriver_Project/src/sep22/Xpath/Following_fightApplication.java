package sep22.Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Following_fightApplication {

	public static void main(String[] args) throws Throwable {
		//Write a script using following() x path in flight Application
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://flights.qedgetech.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[contains(@href,'flights')])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//form[@name='submenus']//following::input[1]")).sendKeys("Advitha");
		driver.findElement(By.xpath("//form[@name='submenus']//following::input[2]")).sendKeys("6409877348");
		driver.findElement(By.xpath("//form[@name='submenus']//following::input[3]")).sendKeys("advitha12@gmail.com");
		driver.findElement(By.xpath("//input[@id='address']")).sendKeys("sharama123");
		new Select(driver.findElement(By.xpath("//form[@name='submenus']//following::select"))).selectByVisibleText("Female");
		driver.findElement(By.xpath("//form[@name='submenus']//following::input[6]")).sendKeys("19-06-1994");
		driver.findElement(By.xpath("//form[@name='submenus']//following::input[7]")).click();
		driver.findElement(By.xpath("//form[@name='submenus']//following::input[8]")).click();
		Thread.sleep(3000);
		driver.quit();
		
		

	}

}
