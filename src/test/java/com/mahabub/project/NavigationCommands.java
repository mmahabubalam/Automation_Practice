package com.mahabub.project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class NavigationCommands extends BaseDriver{
	
	String url = "https://nagad.com.bd";
	
	@Test
	public void navigateTest() throws InterruptedException {
		driver.manage().window();
		driver.get(url);
		Thread.sleep(1000);
		
		WebElement offer = driver.findElement(By.xpath("//ul[@class='menu']/li[2]/a[1]"));
		offer.click();
		Thread.sleep(5000);
		
		WebElement aboutus = driver.findElement(By.xpath("//ul[@class='menu']/li[3]/a[1]"));
		aboutus.click();
		Thread.sleep(5000);
		
		driver.navigate().back();
		Thread.sleep(2000);
		
		driver.navigate().back();
		Thread.sleep(2000);
		
		driver.navigate().refresh();
		Thread.sleep(2000);
	}
}
