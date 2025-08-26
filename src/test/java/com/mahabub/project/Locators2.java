package com.mahabub.project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Locators2 extends BaseDriver {
    
	@Test  
	public void firstTest() throws InterruptedException {
		
		driver.manage().window();
		driver.get("https://nagad.com.bd/contact");
		//driver.get("https://member.daraz.com.bd/user/login");
		Thread.sleep(1000);
		
		System.out.println("Website's Title : ");
		System.out.println(driver.getTitle());
		//---------------------------------------------------------------> > Locators: 
		
		//By ID
//		WebElement name = driver.findElement(By.id("name")); 
//		name.sendKeys("Rehan Rahman");
//		Thread.sleep(1000);
//		
//		//By Name
//		WebElement Name = driver.findElement(By.name("purpose"));
//		Name.click();
//		Thread.sleep(3000);
//		
		
//		//By link
//		WebElement link = driver.findElement(By.linkText("Send"));
//		link.click();
//		Thread.sleep(3000);
		
		
//		//By Class 
//		WebElement Class = driver.findElement(By.tagName("button"));
//		Class.click();
//		Thread.sleep(3000);  
		
		
		
//		Custom X Path =>> //tagName[@attribute='value']
//		WebElement send = driver.findElement(By.xpath("//button[normalize-space()='Send']"));
//		
		
		WebElement msg = driver.findElement(By.xpath("//h2[text()='Contact Form']"));
		
		Thread.sleep(3000);
		
	}
	
	
}