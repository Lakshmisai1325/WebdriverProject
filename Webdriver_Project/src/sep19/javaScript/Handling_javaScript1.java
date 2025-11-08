package sep19.javaScript;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_javaScript1 {

	public static void main(String[] args) throws Throwable {
		// Write a script by using javaScript
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//create object for javascriptExecutor
		JavascriptExecutor js =(JavascriptExecutor)driver;
		//lunch URL
		js.executeScript("window.location='https://Amazon.com'");
		Thread.sleep(5000);
		//print title and length of title
		String pagetitle = js.executeScript("return document.title").toString();
		System.out.println(pagetitle);
		System.out.println(pagetitle.length());
		//print URL and length of URL
		String pageurl = js.executeScript("return document.URL").toString();
		System.out.println(pageurl);
		System.out.println(pageurl.length());
		//print domain name and length of domain name
		String domain_Name = js.executeScript("return document.domain").toString();
		System.out.println(domain_Name);
		System.out.println(domain_Name.length());
		Thread.sleep(2000);
		driver.quit();
	}

}
