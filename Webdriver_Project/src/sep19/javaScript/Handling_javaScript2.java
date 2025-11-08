package sep19.javaScript;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_javaScript2 {

	public static void main(String[] args) throws Throwable {
		// Write a script scroll from top to bottom and bottom to top of web page
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//create object for javascriptExecutor
		JavascriptExecutor js = (JavascriptExecutor)driver;
		//lunch URL
		js.executeScript("window.location='https://www.myntra.com/'");
		Thread.sleep(5000);
		//scroll Vertically from top to bottom
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(2000);
		//scroll from bottom to top vertically
		js.executeScript("window.scrollTo(document.body.scrollHeight,0)");
		Thread.sleep(2000);
		//scroll certain pixel
		js.executeScript("window.scrollBy(0,1000)");
		Thread.sleep(2000);
		driver.quit();
		

	}

}
