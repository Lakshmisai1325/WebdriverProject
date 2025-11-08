package sep2.webdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Verify_Title {

	public static void main(String[] args) throws Throwable {
		//Writing a script to verify expected matches with actual 
		
	/*	WebDriver X = new ChromeDriver();
		X.manage().window().maximize();
		X.manage().deleteAllCookies();
		//lunch url
		X.get("https://Google.com");
		Thread.sleep(5000);
		String Expected = "google";
		String Actual = X.getTitle();
		//verify expected title matches actual title
		if(Actual.equalsIgnoreCase(Expected)) {
			System.out.println("Title is matching "+ Expected+ "  "+ "Test pass");
		}else {
			System.out.println("Title is not Matching "+ Expected+ "  "+ "Test fail");
		}
		//kill browser
		X.quit(); */

		// writing a script to verify url is secured are not with actual URl
		
	/*	WebDriver Y = new FirefoxDriver();
		Y.manage().deleteAllCookies();
		//lunch url
		Y.get("https://facebook.com");
		Thread.sleep(5000);
		String Exp = "https://";
		String Act = Y.getCurrentUrl();
		if(Act.startsWith(Exp)) {
			System.out.println("URL is secured "+ Exp + "  "+ Act + " "+ "Test is pass");
		}else {
			System.out.println("URL is Not secured "+ Exp + "  "+ Act + " "+ "Test is Fail");
		}
		Y.quit();  */
		
		//Writing a script to verify title found in source page by using getPageSource() method
		WebDriver Z = new ChromeDriver();
		Z.manage().window().maximize();
		Z.manage().deleteAllCookies();
		Z.get("https://google.com");
		Thread.sleep(5000);
		String Expec = "Google";
		String Actu = Z.getPageSource();
		if(Actu.contains(Expec)) {
			System.out.println("Title Found in pageSource page "+" Title pass");
		}else {
		 System.out.println("Title not found in pageSource page "+" Title fail");
		}
		Z.quit();
	}

}
