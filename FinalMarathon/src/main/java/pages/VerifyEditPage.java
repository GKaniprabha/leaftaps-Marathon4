package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import base.ProjectSpecificMethod;

public class VerifyEditPage extends ProjectSpecificMethod{

	public VerifyEditPage(RemoteWebDriver driver) {
		this.driver=driver;
	}
	public VerifyEditPage verifyEdit() {
		String msg = driver.findElement(By.xpath("//span[contains(@class,'toastMessage')]")).getText();
		System.out.println("EditPage: "+msg);
		System.out.println("Edit Individual Completed.");
		return this;
	}

}
