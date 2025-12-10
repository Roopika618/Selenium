package testing;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Screens {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		File photo = driver.getScreenshotAs(OutputType.FILE);
		File screenshot = new File("./Screenshot/img.png");
		FileHandler.copy(photo, screenshot)	;
		System.out.println("Screenshot saved");
		driver.quit();

	}

}
