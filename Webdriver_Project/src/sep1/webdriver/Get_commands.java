package sep1.webdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;


public class Get_commands {

	public static void main(String[] args) throws Throwable {
		// Create instance object
		WebDriver dr = new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().deleteAllCookies();
		//lunch url
		dr.get("https://Amazon.com");
		//suspends for 5 seconds
		Thread.sleep(5000);
		//print and length of title
		String page_title = dr.getTitle();
		System.out.println(page_title);
		System.out.println(page_title.length());
		//print url and length of url
		String Crr_url = dr.getCurrentUrl();
		System.out.println(Crr_url);
		System.out.println(Crr_url.length());
		dr.quit();
		
	/*	WebDriver Drr = new FirefoxDriver();
		Drr.get("https://Amazon.com");
		Thread.sleep(5000);
		String page_title = Drr.getTitle();
		System.out.println(page_title);
		System.out.println(page_title.length());
		Drr.quit();*/
		
		
	}

}
