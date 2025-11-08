package sep26.ConditionalMethods;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screen_shotWithFormat {

	public static void main(String[] args) throws Throwable {
		// Write a script to take screen shot directly by selenium by using date
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://facebook.com");
		Thread.sleep(4000);
		Date date = new Date();
		DateFormat df = new SimpleDateFormat("YYYY-MM-dd hh-mm-ss");
		String datef = df.format(date);
		File screen = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screen, new File("D:/software Testing/Selenium Testing/ScreenShot/"+datef+"  "+"HomePage.png"));
		driver.quit();

	}

}
