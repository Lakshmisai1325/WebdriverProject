package sep26.ConditionalMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radio_buttons {

	public static void main(String[] args) throws Throwable {
		// Write a script collection of radio Buttons in faceBook
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(4000);
		List<WebElement> All_radio = driver.findElements(By.xpath("//label[@class='_58mt']"));
		System.out.println("No of Radio buttons are: "+All_radio.size());
		for (WebElement each : All_radio) {
			System.out.println(each.getText());
		}
		driver.quit();

	}

}
