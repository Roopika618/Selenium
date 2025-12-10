package testing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pro2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/alert");
		Thread.sleep(2000);
		driver.findElement(By.id("accept")).click();
		Alert alert = driver.switchTo().alert();
		Thread.sleep(2000);
		alert.accept();
		driver.findElement(By.id("confirm")).click();
		Alert alert1=driver.switchTo().alert();
		alert1.dismiss();
		Thread.sleep(2000);
		driver.findElement(By.id("prompt")).click();
		Alert alert2=driver.switchTo().alert();
		Thread.sleep(5000);
		alert2.sendKeys("Abc");
		Thread.sleep(3000);
		alert2.accept();


	}

}
