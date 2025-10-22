package com.demoQA.base;

import org.openqa.selenium.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

public class Baseclass {

	static WebDriver driver;
	Point point;
	public Properties property;
	
	
	
	public void loadPropertyFile() {
		
		property = new Properties();
		File file = new File("C:\\Users\\prade\\eclipse-workspace\\playwright\\demoQA\\src\\main\\java\\com\\demoQA\\config\\config.properties");
		try{
		FileInputStream fis= new FileInputStream(file);
		property.load(fis);
		}
		catch(Throwable e){
			
		}
		
	}

	//to load URL
	public static void getUrl(String url,int seconds) {

		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));


	}

	//to initialise driver
	public static WebDriver browserLaunch(String browser) {

		if(browser.equalsIgnoreCase("Chrome"))
		{
			driver=new ChromeDriver();	
		}
		else if(browser.equalsIgnoreCase("Firefox")) {
			driver=new FirefoxDriver();
		}
		else
		{
			System.out.println("invalid driver");
		}
		return driver;
	}
	
	//To close Browser
	public void closeBrowser() {

		driver.close();
	}

	//To get currentTitle
	public String getTitle() {
		return driver.getTitle();
	}

	//to get current Url
	public String getCurrentUrl() {
		
		return driver.getCurrentUrl();
	}
	
	//browser teardown
	
	public void teardown() {
	
	driver.quit();
	
	}

	//to enter input to textbox
public void sendKeys(WebElement element,String input) {
	
	element.sendKeys(input);
}

//to check whether element is displayed
public Boolean isDisplayed(WebElement element) {
	
	return element.isDisplayed();
}

//to check whether element is selected
public Boolean isSelected(WebElement element) {
	return element.isSelected();
}

//to check whether element is enableded
public Boolean isEnabled(WebElement element) {
	return element.isEnabled();
}

//to get location of webelement
public Point getLocation(WebElement element) {
	return element.getLocation();	
}

//to clear textbox
public void clearTextbox(WebElement element) {
	element.clear();	
}

//to get attribute
public String getAttribute(WebElement element,String locator) {
	
	return element.getAttribute(locator);
}

//to take screenshot
public void takeScreenshot(String location) {
	File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	File destination= new File(location);
	try {
		FileHandler.copy(source, destination);
	} catch (IOException e) {
		e.printStackTrace();
	}
	
}













}
