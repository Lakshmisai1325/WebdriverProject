package sep5.WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidateLogin {

	public static void main(String[] args) throws Throwable {
		
		//store login data in two dimension
		String Login[][] = {{"Admin","Qeddge123!@#"},
							{"test","Qedge123!@#"},
							{"Admin","Qedge"},
							{"","Qedge123!@#"},
							{"Admin",""},
							{"",""},
							{"Admin","Qedge123!@#"}};
		for(int i=0;i<Login.length;i++) {
			WebDriver drr = new ChromeDriver();
			drr.manage().window().maximize();
			drr.manage().deleteAllCookies();
			drr.get("http://orangehrm.qedgetech.com");
			Thread.sleep(5000);
			WebElement username = drr.findElement(By.xpath("//input[@id='txtUsername']"));
			username.clear();
			username.sendKeys(Login[i][0]);
			WebElement password = drr.findElement(By.xpath("//input[@id='txtPassword']"));
			password.clear();
			password.sendKeys(Login[i][1]);
			drr.findElement(By.name("Submit")).click();
			Thread.sleep(2000);
			String Expected = "dashboard";
			String Actual = drr.getCurrentUrl();
			if(Actual.contains(Expected)) {
				System.out.println("Login Successfull "+Expected + "  "+ Actual +"  "+"Test Pass");
			}else {
				String Error_message = drr.findElement(By.xpath("//span[@id='spanMessage']")).getText();
				System.out.println(Error_message + Expected + " "+Actual+ "  "+"Test Fail");
			}
			drr.quit();
		}
		
	}

}
