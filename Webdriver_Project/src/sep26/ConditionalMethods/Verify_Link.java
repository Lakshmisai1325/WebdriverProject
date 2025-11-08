package sep26.ConditionalMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Link {

	public static void main(String[] args)throws Throwable {
		//Write a script to Verify a link in google
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.google.com/");
		Thread.sleep(4000);
		try {
			if(driver.findElement(By.linkText("Demo")).isDisplayed()) {
				System.out.println("Link found in Google page");
			}
		} catch (Exception e) {
			System.out.println("Link Not Found in Google page");
		}
		Thread.sleep(2000);
		driver.quit();

	}

}
