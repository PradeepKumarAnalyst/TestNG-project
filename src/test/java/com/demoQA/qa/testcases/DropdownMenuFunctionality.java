package com.demoQA.qa.testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.demoQA.base.Baseclass;

public class DropdownMenuFunctionality extends Baseclass {

	WebDriver driver ;

	@BeforeMethod
	public void setup() {
		loadPropertyFile();
		driver = browserLaunch(property.getProperty("browser"));
		getUrl(property.getProperty("url"), 5);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));


	}

	@AfterMethod
	public void tearDown() {

		driver.quit();	
	}


	@Test(priority=1)
	public void CheckIfClickingExpandIconDisplaysSubfolders() {


		WebElement element=driver.findElement(By.xpath("//h5[text()='Elements']"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)",element);
		element.click();
		driver.findElement(By.xpath("//div[text()='Elements']")).click();
		Assert.assertTrue(driver.findElement(By.id("item-0")).isDisplayed());

	}
	@Test(priority=2)
	public void CheckIfClickingCollapseIconHidesSubfolders() throws InterruptedException {
		WebElement element=driver.findElement(By.xpath("//h5[text()='Elements']"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)",element);
		element.click();

		driver.findElement(By.xpath("//div[text()='Elements']")).click();
		Assert.assertTrue(driver.findElement(By.id("item-0")).isEnabled());
		driver.findElement(By.xpath("//div[text()='Elements']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//span[text()='Text Box']")).
				isEnabled());




	}



}
