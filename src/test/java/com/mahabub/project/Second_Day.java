package com.mahabub.project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Second_Day extends BaseDriver {
	
	String txt = "Demo Text";
	
	@Test
	public void second_class() throws InterruptedException {
		
		driver.manage().window();
		driver.get("https://demoqa.com/automation-practice-form");
		Thread.sleep(2000);
		
		System.out.println("Website's Title : ");
		System.out.println(driver.getTitle());
		
		// ------------------------->> Locators
		
		
		WebElement Title = driver.findElement(By.className("practice-form-wrapper"));
		String intro = Title.getText();
		
		
		WebElement firstName = driver.findElement(By.id("firstName"));
		firstName.sendKeys(intro);
		Thread.sleep(1000);
		
		WebElement lastName = driver.findElement(By.id("lastName"));
		lastName.sendKeys(intro);
		Thread.sleep(1000);
		
		
		
		WebElement email = driver.findElement(By.xpath("//input[@id='userEmail']"));
		System.out.println("placeholder value: "+ email.getAttribute("placeholder"));
		System.out.println("class value: "+ email.getAttribute("class"));
		email.sendKeys("test@nomail.com");
		Thread.sleep(1000);
				 
		WebElement sports = driver.findElement(By.xpath("//label[normalize-space()='Sports']"));
		
		if(!sports.isSelected()) {
			sports.click();
			Thread.sleep(1000);
		}else {
			System.out.println("Already Selected");
			Thread.sleep(1000);
		}
		
		
		WebElement text = driver.findElement(By.xpath("//h1[normalize-space()='Practice Form']"));
		System.out.println("CSS Value: Font Size = " + text.getCssValue("font-size"));
		System.out.println("CSS Value: Font Colour = " + text.getCssValue("color"));
	
	}
 
}
