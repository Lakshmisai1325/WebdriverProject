package sep30.OOPS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Parent {
public static WebDriver driver;
public static void adminLogin(String user,String pass) {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.get("http://orangehrm.qedgetech.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.xpath("//input[@id='txtUsername']")).sendKeys(user);
	driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys(pass);
	driver.findElement(By.name("Submit")).click();
	
}
public static void adminLogout() {
	driver.quit();
}
}
