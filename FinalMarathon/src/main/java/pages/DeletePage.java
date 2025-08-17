package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.remote.RemoteWebDriver;

import base.ProjectSpecificMethod;

public class DeletePage extends ProjectSpecificMethod{

	public DeletePage(RemoteWebDriver driver) {
		this.driver=driver;
	}
	public DeletePage select() {
		driver.findElement(By.xpath("//span[text()='Delete']")).click();
		return this;
	}
	public DeletePage msg() {
		String msg = driver.findElement(By.xpath("//span[contains(@class,'toastMessage')]")).getText();
		 System.out.println(msg);
		return this;
	}
	public VerifyDeletePage inputName() throws InterruptedException {
		driver.findElement(By.xpath("//input[@class='slds-input']")).sendKeys("Kumars",Keys.ENTER);
		Thread.sleep(3000);
		return new VerifyDeletePage(driver);
	}


}
