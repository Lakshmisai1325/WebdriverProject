package sep25.Calender;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Checkbox {

	public static void main(String[] args) throws Throwable {
		// write a Script to verify check box
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		Thread.sleep(4000);
		WebElement checkbox = driver.findElement(By.id("remember"));
		//verify check box is true or false
		boolean value = checkbox.isSelected();
		System.out.println(value);
		if(value) {
			checkbox.click();
		}else {
			checkbox.click();
		}
		Thread.sleep(3000);
		driver.quit();
	}

}
