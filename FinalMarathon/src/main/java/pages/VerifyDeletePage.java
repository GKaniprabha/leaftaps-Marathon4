package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import base.ProjectSpecificMethod;

public class VerifyDeletePage extends ProjectSpecificMethod{

	public VerifyDeletePage(RemoteWebDriver driver) {
		this.driver=driver;
	}
	public VerifyDeletePage verifyDelete() {
		String verify = driver.findElement(By.xpath("//span[text()='No items to display.']")).getText();
		System.out.println("DeletePage: "+verify);
		System.out.println("Delete Individual Completed.");
		return this;
	}
}
