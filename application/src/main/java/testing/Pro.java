package testing;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pro {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		WebElement things = driver.findElement(By.id("searchDropdownBox"));
		things.click();
		Thread.sleep(2000);
		Select select = new Select(things);
		Thread.sleep(2000);
		select.selectByVisibleText("Books");
		things.click();
		Thread.sleep(2000);
		things.submit();
		
	}

}
