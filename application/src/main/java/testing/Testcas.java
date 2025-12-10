package testing;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Testcas {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(5000);
		WebElement username = driver.findElement(By.name("username"));
		username.sendKeys("rsr55325");
		Thread.sleep(2000);
		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys("Anbu45");
		Thread.sleep(2000);
		WebElement button = driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[1]/div[3]/button/div"));
				button.click();
		

	}
}