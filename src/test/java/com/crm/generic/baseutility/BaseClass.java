package com.crm.generic.baseutility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {
	@BeforeSuite 
	public void configBS() {
		System.out.println("======connect to db and report config========");
	}
	
	@BeforeClass
	public void configBc() {
		System.out.println("======launch the browser========");
	}
	@AfterClass
	public void configAc() {
		System.out.println("======close the browser========");
	}
	
	
	@BeforeMethod
	public void configBM() {
		System.out.println("======login to app========");
	}
	@AfterMethod
	public void configAM() {
		System.out.println("======logout========");
	}
	
	
	@AfterSuite
	public void configAS() {
		System.out.println("======close db and report backup========");
	}

}
