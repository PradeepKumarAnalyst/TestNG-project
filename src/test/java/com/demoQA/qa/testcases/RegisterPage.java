package com.demoQA.qa.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demoQA.base.Baseclass;

public class RegisterPage extends Baseclass {
	WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		loadPropertyFile();
		driver=browserLaunch(property.getProperty("browser"));
		getUrl(property.getProperty("url"), 5);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
	}
	@AfterMethod
	public void teardown() {
		closeBrowser();
		
	}
	@Test(priority=1)
	public void verifySuccessfulRegistrationByFillingAllFields() {
		
		WebElement element=driver.findElement(By.xpath("//h5[text()='Elements']"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)",element);
		element.click();
		WebElement bookStoreApplicationMenu=driver.findElement(By.xpath("//div[text()='Book Store Application']"));
		js.executeScript("arguments[0].scrollIntoView(true)",bookStoreApplicationMenu);
		bookStoreApplicationMenu.click();
		driver.findElement(By.xpath("//span[text()='Login']")).click();
		
		WebElement newUserButton=driver.findElement(By.id("newUser"));
		js.executeScript("arguments[0].scrollIntoView(true)",newUserButton);
		newUserButton.click();
		
		
		WebElement registerBtn=driver.findElement(By.id("register"));
		js.executeScript("arguments[0].scrollIntoView(true)",registerBtn);
		
		driver.findElement(By.id("firstname")).sendKeys("pradeep");
        js.executeScript("window.scrollBy(0,1000)");

		driver.findElement(By.id("lastname")).sendKeys("Kumar");
		driver.findElement(By.id("userName")).sendKeys("pradeepKumarM");
		driver.findElement(By.id("password")).sendKeys("Pradeep@123");
		try {
		    Thread.sleep(5000); // sleep for 5 seconds
		} catch (InterruptedException e) {
		    e.printStackTrace();
		}
		registerBtn.click();
		
		boolean isAlertPresent = false;
		try {
		    driver.switchTo().alert();
		    isAlertPresent = true;
		} catch (NoAlertPresentException e) {
		    isAlertPresent = false;
		}
	
	Assert.assertTrue(isAlertPresent, "Registration is not successful");

	
	
	
	}	
}
