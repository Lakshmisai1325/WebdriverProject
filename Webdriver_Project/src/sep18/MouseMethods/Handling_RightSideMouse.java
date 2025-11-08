package sep18.MouseMethods;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handling_RightSideMouse {

	public static void main(String[] args) throws Throwable {
		// Write a script to handling Right clicking Mouse
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://google.com");
		Thread.sleep(5000);
		Actions ac = new Actions(driver);
		ac.moveToElement(driver.findElement(By.linkText("Gmail")));
		ac.contextClick().perform();
		Thread.sleep(4000);
		//create object for Robot class
		Robot rt = new Robot();
		//robot should press down Arrow key
		rt.keyPress(KeyEvent.VK_DOWN);
		rt.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(4000);
		rt.keyPress(KeyEvent.VK_DOWN);
		rt.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(4000);
		rt.keyPress(KeyEvent.VK_ENTER);
		Thread.sleep(2000);
		Set<String> All_wins = driver.getWindowHandles();
		Object brw[] = All_wins.toArray();
		String Parent = brw[0].toString();
		String child = brw[1].toString();
		driver.switchTo().window(child);
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		ac.moveToElement(driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/header/div/div[5]/a[2]/span"))).click().perform();
		Thread.sleep(2000);
		driver.close();
		driver.switchTo().window(Parent);
		System.out.println(driver.getTitle());
		ac.moveToElement(driver.findElement(By.linkText("Images"))).click().perform();	
		Thread.sleep(2000);
		driver.quit();
		//in this script we used two concepts and is Robot class for right click mouse and Multiple Windows handling 
	}

}
