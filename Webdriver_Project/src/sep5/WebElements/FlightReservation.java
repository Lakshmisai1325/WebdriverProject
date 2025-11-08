package sep5.WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlightReservation {

	public static void main(String[] args) throws Throwable {
		// Flight Registration
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://flights.qedgetech.com/");
		Thread.sleep(5000) ;
		driver.findElement(By.partialLinkText("Regist")).click();
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Lakshmi");
		driver.findElement(By.xpath("//input[@id='contact']")).sendKeys("7793933738");
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("lakshmisai6729@gmail.com");
		driver.findElement(By.xpath("//input[@id='address']")).sendKeys("L@kshmi123#");
		driver.findElement(By.xpath("//select[@name='gender']")).sendKeys("F");
		driver.findElement(By.xpath("//input[@id='popupDatepicker']")).sendKeys("13-04-2000");
		driver.findElement(By.xpath("//label[contains(text(),'By Clicking Register button you agree to the QEdge')]")).click();
		driver.findElement(By.xpath("//input[@name='submit']")).click();
		Thread.sleep(5000);
		driver.quit();
	}

}
