package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import base.ProjectSpecificMethod;

public class VerifyCreatePage extends ProjectSpecificMethod{

	public VerifyCreatePage(RemoteWebDriver driver) {
		this.driver=driver;
	}
	public VerifyCreatePage verify() {
		String message = driver.findElement(By.xpath("//span[@class='toastMessage slds-text-heading--small forceActionsText']")).getText();
		System.out.println("VerifyMessage: "+message);
		System.out.println("Create Individual Completed.");
		return this; 
	}
	
}
