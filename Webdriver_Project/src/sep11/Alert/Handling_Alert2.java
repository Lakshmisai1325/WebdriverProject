package sep11.Alert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Handling_Alert2 {

	public static void main(String[] args) throws Throwable {
		// Handling Alert Pop up window by adding Text in text box
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		String Alert_Message = driver.switchTo().alert().getText();
		System.out.println(Alert_Message);
		Thread.sleep(5000);
		driver.switchTo().alert().sendKeys("Selenium Testing");
		Thread.sleep(1000);
		driver.switchTo().alert().accept();
		Thread.sleep(1000);
		String mess = driver.findElement(By.xpath("//p[@id='result']")).getText();
		System.out.println(mess);
		Thread.sleep(1000);
		driver.quit();
	}

}
