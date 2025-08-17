package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import base.ProjectSpecificMethod;

public class RecentlyViewCreate extends ProjectSpecificMethod{

	public RecentlyViewCreate(RemoteWebDriver driver) {
		this.driver=driver;
	}
	public RecentlyViewCreate newIndividual() {
		driver.findElement(By.xpath("//div[text()='New']")).click();
		return this; 
	}
	public RecentlyViewCreate lastName() {
		driver.findElement(By.xpath("//input[contains(@class,'lastName compound')]")).sendKeys("Kumars");
		return this; 
	}
	public VerifyCreatePage save() {
		driver.findElement(By.xpath("(//span[text()='Save'])[2]")).click();
		return new VerifyCreatePage(driver); 
	}
    
}
