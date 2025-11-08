package sep8.FindElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Counting_AllLinks {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		//get collection of all links in webpage which are stored in html tag a
		List<WebElement> All_Links = driver.findElements(By.tagName("a"));
		System.out.println(All_Links.size());
		//printing each postion link text and all urls
		for (WebElement links : All_Links) {
			System.out.println(links.getText());
			System.out.println(links.getAttribute("href"));
		}
		driver.quit();

	}

}
