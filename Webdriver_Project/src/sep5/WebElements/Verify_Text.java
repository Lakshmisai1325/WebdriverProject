package sep5.WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Text {

	public static void main(String[] args) throws Throwable {
		// Script to capture gmail text and url from google page
		WebDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.manage().deleteAllCookies();
		Driver.get("https://google.com");
		Thread.sleep(5000);
		//capture gmail text from google page
		String x = Driver.findElement(By.linkText("Gmail")).getText();
		System.out.println(x);
		//capture gmail property value
		String y = Driver.findElement(By.xpath("//a[normalize-space()='Gmail']")).getAttribute("href");
		System.out.println(y);
		Driver.quit();
		
	}

}
