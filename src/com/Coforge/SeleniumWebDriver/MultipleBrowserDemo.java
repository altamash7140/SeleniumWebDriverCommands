package com.Coforge.SeleniumWebDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MultipleBrowserDemo {
	
	WebDriver driver;
	String ChromeBaseURL = "https://www.selenium.dev/downloads/";
	String FireFoxBaseURL = "https://www.hollandandbarrett.com/";
	String EdgeBaseURL = "https://testng.org/";
	@Test(priority=2)

	public void ChromeTest() {
		driver = new ChromeDriver();
		driver.get(ChromeBaseURL);
		driver.manage().window().maximize();
		
		
		String expectedTitle = "Downloads | Selenium";
		String actualTitle = driver.getTitle();
		String URL = driver.getCurrentUrl();
		int urlLength = URL.length();
		System.out.println("Current URL : " + URL);
		System.out.println("URL Length : " + urlLength);
		
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched : Test Script Passed : Did a Wonderful Job...........!");
		}else {
			System.out.println("Title not matched");
		}
		
		String expectedURL = driver.getCurrentUrl();
		String actualURL = URL;
		
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched : Test Script Passed : Did a Wonderful Job...........!");
		}else {
			System.out.println("URL not matched");
		}
		
		int expectedLength = URL.length();
		int actualLength = ChromeBaseURL.length();
		
		
		if(actualLength == expectedLength) {
			System.out.println("Length matched : Test Script Passed : Did a Wonderful Job...........!");
		}else {
			System.out.println("Length not matched");
		}

	}

	@Test(priority=1)
	public void FireFoxTest() {
		
		driver = new FirefoxDriver();
		driver.get(FireFoxBaseURL);
		driver.manage().window().maximize();
		
		
		
		String expectedTitle = "Holland & Barrett - The UK's Leading Health & Wellness Store";
		String actualTitle = driver.getTitle();
		String URL = driver.getCurrentUrl();
		int urlLength = URL.length();
		System.out.println("Current URL : " + URL);
		System.out.println("URL Length : " + urlLength);
		
		
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched : Test Script Passed : Did a Wonderful Job...........!");
		}else {
			System.out.println("Title not matched");
		}
		
		String expectedURL = driver.getCurrentUrl();
		String actualURL = URL;
		
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched : Test Script Passed : Did a Wonderful Job...........!");
		}else {
			System.out.println("URL not matched");
		}
		
		int expectedLength = URL.length();
		int actualLength = FireFoxBaseURL.length();
		
		
		if(actualLength == expectedLength) {
			System.out.println("Length matched : Test Script Passed : Did a Wonderful Job...........!");
		}else {
			System.out.println("Length not matched");
		}		

	}
	@Test(priority=0)
	public void EdgeTest() {
		driver = new EdgeDriver();
		driver.get(EdgeBaseURL);
		driver.manage().window().maximize();
		
		
		
		String expectedTitle = "TestNG Documentation";
		String actualTitle = driver.getTitle();
		String URL = driver.getCurrentUrl();
		int urlLength = URL.length();
		System.out.println("Current URL : " + URL);
		System.out.println("URL Length : " + urlLength);
		
		
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched : Test Script Passed : Did a Wonderful Job...........!");
		}else {
			System.out.println("Title not matched");
		}
		
		String expectedURL = driver.getCurrentUrl();
		String actualURL = URL;
		
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL matched : Test Script Passed : Did a Wonderful Job...........!");
		}else {
			System.out.println("URL not matched");
		}
		
		int expectedLength = URL.length();
		int actualLength = EdgeBaseURL.length();
		
		
		if(actualLength == expectedLength) {
			System.out.println("Length matched : Test Script Passed : Did a Wonderful Job...........!");
		}else {
			System.out.println("Length not matched");
		}	

	}
	


}
