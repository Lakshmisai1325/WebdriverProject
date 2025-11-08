package sep19.javaScript;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateElement {

	public static void main(String[] args) throws Throwable {
		//Write a script to Locate Element
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.location='http://orangehrm.qedgetech.com/'");
		Thread.sleep(4000);
		js.executeScript("document.querySelector(\"#txtUsername\").value='Admin'");
		Thread.sleep(2000);
		js.executeScript("document.getElementById('txtPassword').value='Qedge123!@#'");
		js.executeScript("document.querySelector('#btnLogin').click()");
		String Expected = "dashboard";
		String Actual = js.executeScript("return document.URL").toString();
		if(Actual.contains(Expected)) {
			System.out.println("Login Successfull"+Expected +"   "+Actual+"  "+"Test pass");
		}else {
			//capture error message
			String Error_msg = js.executeScript("return document.querySelector(\"#spanMessage\").innerHTML").toString();
			System.out.println(Error_msg+"    "+ Expected +"    "+Actual+ "  "+"Test Fail");
		}
		Thread.sleep(2000);
		driver.quit();

	}

}
