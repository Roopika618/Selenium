package selen;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Capabilities;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.remote.RemoteWebDriver;
public class Capab {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		ChromeDriver fg = new ChromeDriver();
		Capabilities cap = ((RemoteWebDriver)fg).getCapabilities();
		System.out.println(cap.getBrowserName());
		System.out.println(cap.getBrowserVersion());
		System.getProperties().list(System.out);
		System.out.println("Os name"+System.getProperty("os.name"));

	}

}
