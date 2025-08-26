package com.mahabub.project;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SuitsClass {
	
	@Test(priority = 3)
	public void testc() {
		System.out.println("this is main test...333");
	}
	
	@Test(priority = 2)
	public void testA() {
		System.out.println("this is main test...222");
	}
	
	
	@Test(priority = 1)
	public void test() {
		System.out.println("this is main test...111");
	}
	
	
	@BeforeSuite
	public void test1() {
		System.out.println("this is before suits");
	}
	
	@BeforeTest
	public void test2() {
		System.out.println("Before Testss....");
	}
	

}
