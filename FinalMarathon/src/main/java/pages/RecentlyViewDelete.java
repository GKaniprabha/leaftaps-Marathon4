package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import base.ProjectSpecificMethod;

public class RecentlyViewDelete extends ProjectSpecificMethod{

	public RecentlyViewDelete(RemoteWebDriver driver) {
		this.driver=driver;
	}
	public RecentlyViewDelete titleIndividual() {
		WebElement clk = driver.findElement(By.xpath("//a[@title='Individuals']//span[1]"));
		driver.executeScript("arguments[0].click();", clk);
		return this; 
	}
	public RecentlyViewDelete input() throws InterruptedException {
		WebElement name =driver.findElement(By.xpath("//input[@name='Individual-search-input']"));
		name.sendKeys("Kumars");
		name.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		return this; 
	}
	public RecentlyViewDelete button() throws InterruptedException {
		WebElement pop = driver.findElement(By.xpath("//div[@class='forceVirtualActionMarker forceVirtualAction']/a[@role='button']"));
		driver.executeScript("arguments[0].click();", pop);////div[@class='uiPopupTrigger']
		return this; 
	}
	public DeletePage delete() throws InterruptedException {
		WebElement delete = driver.findElement(By.xpath("//a[@role='menuitem']/div[@title='Delete']"));
		driver.executeScript("arguments[0].click();", delete);
		Thread.sleep(3000);
		return new DeletePage(driver);
	}
}
