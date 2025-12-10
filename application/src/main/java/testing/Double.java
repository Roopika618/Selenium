package testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Double {
	WebDriver driver;
	public Double(WebDriver driver) {
		this.driver=driver;
	}
	public void open() {
		driver.get("https://www.amazon.in/");
	}
	public void search(String productname) {
		WebElement box = driver.findElement(By.id("twotabsearchtextbox"));
		box.sendKeys(productname);
		driver.findElement(By.id("nav-search-submit-button")).click();;
		System.out.println("executed successfully");
		
	}
	

}
