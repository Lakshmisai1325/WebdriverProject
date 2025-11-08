package sep19.javaScript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollToElement {

	public static void main(String[] args) throws Throwable {
		// Write a script scrollToElement
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.location='https://jqueryui.com/droppable/'");
		Thread.sleep(4000);
		//scrolling to particular element in web page by using ScrollIntoView
		WebElement ele = driver.findElement(By.linkText("Slider"));
		js.executeScript("document.scrollIntoView", ele);
		ele.click();
		Thread.sleep(2000);
		driver.quit();
		
	}

}
