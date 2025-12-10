package selen;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Amazon {
	WebDriver driver;
	public Amazon(WebDriver driver) {
		this.driver=driver;
	}
	public void jo() {
		driver.get("https://www.amazon.in/");
	}
	public void fo() throws InterruptedException {
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("phone");
		driver.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(2000);
		driver.quit();
		
	}
	
}
