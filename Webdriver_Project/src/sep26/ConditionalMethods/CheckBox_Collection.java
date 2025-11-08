package sep26.ConditionalMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox_Collection {

	public static void main(String[] args)throws Throwable {
		//Write a script to collect All Check boxes IRCTC
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.irctc.co.in/nget/train-search");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//button[normalize-space()='OK']")).click();
		List<WebElement> All_checkbox = driver.findElements(By.xpath("//label[@class='css-label_c t_c']"));
		System.out.println("No of Checkboxes are :: "+All_checkbox.size());
		for (WebElement each : All_checkbox) {
			System.out.println(each.getText());
		}
		Thread.sleep(2000);
		driver.quit();
		

	}

}
