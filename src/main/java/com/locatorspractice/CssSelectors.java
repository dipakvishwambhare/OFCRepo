package com.locatorspractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CssSelectors {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://support.orangehrm.com/portal/en/signin");

		// CSS selectors
		Thread.sleep(3000);
		// driver.findElement(By.cssSelector("input")).sendKeys("dipak@patseer.com");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		
		driver.findElement(By.cssSelector("#login_id"));
		driver.findElement(By.cssSelector(".textbox"));
		driver.findElement(By.cssSelector("input"));
		driver.findElement(By.cssSelector("[autocorrect ='off']"));
		
		
		driver.findElement(By.xpath(//input[contains ()]))
		
		
		
		WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login_id")));
		email.sendKeys("dipak@patseee.com");
		driver.close();
		
		
		
		
		
		

		// driver.findElement(By.id("login_id")).sendKeys("dipak@patseer.com");

	}

}
