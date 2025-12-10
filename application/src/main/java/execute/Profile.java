package execute;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Profile {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
 		ChromeDriver driver = new ChromeDriver();
 		driver.manage().window().maximize();
 		driver.get("https://www.instagram.com/");
 		Thread.sleep(5000);
 		driver.findElement(By.name("username")).sendKeys("rsr55325");
 		Thread.sleep(2000);
 		driver.findElement(By.name("password")).sendKeys("Anbu45");
 		Thread.sleep(2000);
 		driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[1]/div[3]/button/div")).click();
 		Thread.sleep(2000);
 		driver.findElement(By.xpath("//a[contains(@href,'/rsr55325/')]")).click();
 		Thread.sleep(2000);
 		
	}

}
