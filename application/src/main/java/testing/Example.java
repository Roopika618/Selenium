package testing;

import java.io.File;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Example {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.geeksforgeeks.org/software-testing/software-engineering-white-box-testing/");
		Thread.sleep(2000);
		File ss = driver.getScreenshotAs(OutputType.FILE);
		File pic = new File("./Screenshot/image.png");
		FileHandler.copy(ss, pic);
		System.out.println("success");
	    driver.quit();
	}

}
