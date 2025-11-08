package sep1.webdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class Browsers {

	public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	//delete all cookies in a browser
	driver.manage().deleteAllCookies();
	//lunch url
	driver.get("https://w3schools.com");
	Thread.sleep(5000);
	//kill browser
	driver.close();
	
	}

}
