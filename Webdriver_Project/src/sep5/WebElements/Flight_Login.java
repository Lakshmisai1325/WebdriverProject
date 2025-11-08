package sep5.WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flight_Login {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		String login[][] = {
							{"lakshmisai672@gmail.com","L@kshmi123#"},
							{"lakshmisai6729@gmail.com","l@#kshmi"},
							{"lakshmisai672@gmail.com","L@kshmi67"},
							//{" ","L@kshmi123#"},{"lakshmisai6729@gmail.com"," "},
							//{" "," "},
							{"lakshmisai6729@gmail.com","L@kshmi123#"}} ;
		for(int i=0;i<login.length;i++) {
			WebDriver drr = new ChromeDriver();
			drr.manage().window().maximize();
			drr.manage().deleteAllCookies();
			drr.get("https://flights.qedgetech.com");
			Thread.sleep(5000);
			WebElement email = drr.findElement(By.xpath("//input[@placeholder='Email ID']"));
			email.clear();
			email.sendKeys(login[i][0]);
			WebElement password = drr.findElement(By.xpath("//input[@placeholder='Password']"));
			password.clear();
			password.sendKeys(login[i][1]);
			drr.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
			Thread.sleep(5000);
			String Expected = "lakshmi";
			String Actual = drr.getCurrentUrl();
			if(Actual.contains(Expected)) {
				System.out.println("Login Successfull "+Expected + "  "+ Actual +"  " + "Test Pass");
			}else {
				String errorMessage = drr.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissable']")).getText();
				System.out.println(errorMessage +Expected+ " "+Actual+ " "+ "TestFail");
			}
			drr.quit();
		}

	}

}
