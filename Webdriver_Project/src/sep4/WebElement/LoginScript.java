package sep4.WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class LoginScript {

	public static void main(String[] args) throws Throwable {
		// write a script login to orange hrm by using webelements methods
	/*	WebDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.manage().deleteAllCookies();
		Driver.get("http://orangehrm.qedgetech.com");
		Thread.sleep(8000);
		Driver.findElement(By.name("txtUsername")).sendKeys("Admin");
		Driver.findElement(By.id("txtPassword")).sendKeys("Qedge123!@#");
		Driver.findElement(By.name("Submit")).click();
		Thread.sleep(5000);
		Driver.quit();  */
		
		WebDriver drr = new ChromeDriver();
		drr.manage().window().maximize();
		drr.manage().deleteAllCookies();
		drr.get("https://profile.w3schools.com/");
		Thread.sleep(5000);
		drr.findElement(By.name("email")).sendKeys("Admin@gmail.com");
		drr.findElement(By.xpath("//input[@placeholder='password']")).sendKeys("qedge12@#");
		drr.findElement(By.xpath("//button[normalize-space()='Sign in']")).click();
		Thread.sleep(5000);
		drr.quit();
		
		
	}

}
