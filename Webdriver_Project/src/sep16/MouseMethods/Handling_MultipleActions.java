package sep16.MouseMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handling_MultipleActions {

	public static void main(String[] args) throws Throwable {
		// write a script top perform multiple actions
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://flipkart.com");
		Thread.sleep(5000);
		Actions ac = new Actions(driver);
		ac.moveToElement(driver.findElement(By.xpath("//span[contains(text(),'Fashion')]"))).perform();
		Thread.sleep(2000);
		ac.moveToElement(driver.findElement(By.linkText("All"))).click().perform();
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		ac.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Electronics']"))).click().perform();
		Thread.sleep(2000);
		ac.moveToElement(driver.findElement(By.linkText("Apple"))).click().perform();
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		ac.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Baby & Kids']"))).click().perform();
		Thread.sleep(2000);
		ac.moveToElement(driver.findElement(By.linkText("Puzzles"))).click().perform();
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		driver.quit();

	}

}
