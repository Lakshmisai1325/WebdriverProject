package sep16.MouseMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handling_Mouse {

	public static void main(String[] args) throws Throwable {
		//Write a Script to perform mouse and keyboard methods
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://gmail.com");
		Thread.sleep(5000);
		Actions ac = new Actions(driver);
		ac.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Create account']"))).click().perform();
		for(int i=1;i<=3;i++) {
			Thread.sleep(4000);
			ac.sendKeys(Keys.ARROW_UP).perform();
		}
		Thread.sleep(3000);
		ac.sendKeys(Keys.ENTER).perform();
		driver.findElement(By.name("firstName")).sendKeys("Akkira");
		ac.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Next']"))).click().perform();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='day']")).sendKeys("13");
		ac.moveToElement(driver.findElement(By.xpath("//div[@id='month']//div[@role='combobox']//div"))).click().perform();
		for(int i=1;i<=3;i++) {
			Thread.sleep(3000);
			ac.sendKeys(Keys.ARROW_DOWN).perform();
		}
		ac.sendKeys(Keys.ENTER).perform();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='year']")).sendKeys("2000");
		ac.moveToElement(driver.findElement(By.xpath("//div[@id='gender']//div[@role='combobox']//div"))).click().perform();
		Thread.sleep(3000);
		for(int i=1;i<=1;i++) {
			ac.sendKeys(Keys.ARROW_DOWN).perform();
		}
		ac.sendKeys(Keys.ENTER).perform();
		Thread.sleep(3000);
		ac.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Next']"))).click().perform();
		driver.quit();
	}
	

}
