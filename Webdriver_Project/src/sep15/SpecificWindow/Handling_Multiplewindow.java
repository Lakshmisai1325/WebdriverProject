package sep15.SpecificWindow;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Multiplewindow {

	public static void main(String[] args) throws Throwable {
		// Write a script to handle specific window in Multiple windows.
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://gmail.com");
		Thread.sleep(5000);
		driver.findElement(By.linkText("Help")).click();
		//get collection of all windows
		Set<String> element = driver.getWindowHandles();
		Object wins[] = element.toArray();
		String window1 = wins[0].toString();
		String window2 = wins[1].toString();
		//Switch to child window
		driver.switchTo().window(window2);
		String Expected = "Google Account Help";
		String Actual = driver.getTitle();
		if(Actual.equalsIgnoreCase(Expected)) {
			System.out.println("Title is Matching "+ Expected+ " "+ Actual);
		}else {
			System.out.println("Title is NotMatching "+ Expected+ " "+ Actual);
		}
		Thread.sleep(3000);
		driver.close();
		Thread.sleep(2000);
		driver.switchTo().window(window1);
		//get collection of links in web page
		List<WebElement> All_links = driver.findElements(By.tagName("a"));
		System.out.println(All_links.size());
		for (WebElement each : All_links) {
			System.out.println(each.getText());
		}
		Thread.sleep(1000);
		driver.quit();

	}

}
