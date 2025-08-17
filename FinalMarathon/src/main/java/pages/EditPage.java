package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import base.ProjectSpecificMethod;

public class EditPage extends ProjectSpecificMethod{

	public EditPage(RemoteWebDriver driver) {
		this.driver=driver;
	}
	public EditPage select() {
		driver.findElement(By.xpath("//a[@class='select']")).click();
		return this;
	}
	public EditPage mr() {
		driver.findElement(By.xpath("//a[text()='Mr.']")).click();
		return this;
	}
	public EditPage fName() {
		driver.findElement(By.xpath("//input[contains(@class,'firstName')]")).sendKeys("Ganesh");
		return this;
	}
	public VerifyEditPage save() throws InterruptedException {
		driver.findElement(By.xpath("(//span[text()='Save'])[2]")).click();
		Thread.sleep(2000);
		return new VerifyEditPage(driver);
	}

	
}
