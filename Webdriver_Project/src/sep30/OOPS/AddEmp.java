package sep30.OOPS;

import org.openqa.selenium.By;

public class AddEmp extends Parent{
public static void add_emp(String fname,String lname) {
	driver.findElement(By.xpath("//b[normalize-space()='PIM']")).click();
	driver.findElement(By.xpath("//input[@id='btnAdd']")).click();
	driver.findElement(By.name("firstName")).sendKeys(fname);
	driver.findElement(By.name("lastName")).sendKeys(lname);
	driver.findElement(By.xpath("//input[@id='btnSave']")).click();
}
	public static void main(String[] args) {
		AddEmp.adminLogin("Admin", "Qedge123!@#");
		AddEmp.add_emp("Advitha", "Sharama");
		AddEmp.adminLogout();
	}

}
