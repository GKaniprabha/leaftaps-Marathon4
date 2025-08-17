package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import base.ProjectSpecificMethod;

public class RecentlyViewEdit extends ProjectSpecificMethod{

	public RecentlyViewEdit(RemoteWebDriver driver) {
		this.driver=driver;
	}
	public RecentlyViewEdit titleIndividual() {
		WebElement clk = driver.findElement(By.xpath("//a[@title='Individuals']//span[1]"));
		driver.executeScript("arguments[0].click();", clk);
		return this; 
	}
	public RecentlyViewEdit input() throws InterruptedException {
		WebElement name =driver.findElement(By.xpath("//input[@name='Individual-search-input']"));
		name.sendKeys("Kumars");
		name.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		return this; 
	}
	public RecentlyViewEdit button() throws InterruptedException {
		WebElement ele = driver.findElement(By.xpath("//div[@class='forceVirtualActionMarker forceVirtualAction']/a[@role='button']"));
		driver.executeScript("arguments[0].click();", ele);
		Thread.sleep(3000);
		return this; 
	}
	public EditPage edit() throws InterruptedException {
		WebElement edit = driver.findElement(By.xpath("//a[@title='Edit']/div"));
		driver.executeScript("arguments[0].click();", edit);
		Thread.sleep(3000);
		return new EditPage(driver);
	}
	
}
