package sep11.Alert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Handling_Alert {

	public static void main(String[] args) throws Throwable {
		// Handling Alert popUp window
		WebDriver drr = new FirefoxDriver();
		drr.get("https://mail.rediff.com/cgi-bin/login.cgi");
		Thread.sleep(5000);
		drr.findElement(By.xpath("//button[normalize-space()='Log In']")).click();
		//capture alert text
		String alert_text = drr.switchTo().alert().getText();
		System.out.println(alert_text);
		Thread.sleep(5000);
		drr.switchTo().alert().accept();
		Thread.sleep(5000);
		drr.quit();
	}

}
