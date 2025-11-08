package sep26.ConditionalMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Conditional_Methods {

	public static void main(String[] args) throws Throwable {
		// Write a script Using Conditional Methods in OrangeHRM 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("http://orangehrm.qedgetech.com/");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//input[@id='txtUsername']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("Qedge123!@#");
		driver.findElement(By.xpath("//input[@id='btnLogin']")).click();
		try {
			if(driver.findElement(By.linkText("Admin")).isDisplayed());{
				System.out.println("Employee Login Test Fail");
			}
		} catch (Exception e) {
			System.out.println("Employee Login Test Pass");
		}
		driver.quit();
	}

}
