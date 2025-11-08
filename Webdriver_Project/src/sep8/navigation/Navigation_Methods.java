package sep8.navigation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation_Methods {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver drr = new ChromeDriver();
		drr.manage().window().maximize();
		drr.manage().deleteAllCookies();
		drr.navigate().to("https://google.com");
		//print title
		System.out.println("pagetitle[1] "+ drr.getTitle());
		Thread.sleep(5000);
		//click gmail link in google page
		drr.findElement(By.linkText("Gmail")).click();
		System.out.println("Pagetitle[2] "+drr.getTitle());
		Thread.sleep(5000);
		//click back button
		drr.navigate().back();
		//page title
		System.out.println("pagetitle[3] "+drr.getTitle());
		//click forward button
		drr.navigate().forward();
		//page title
		System.out.println("pagetitle[4]  " + drr.getTitle());
		//click refresh button
		drr.navigate().refresh();
		drr.quit();
		
	}

}
