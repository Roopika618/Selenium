package testing;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Capab {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		Capabilities capabi = ((RemoteWebDriver)driver).getCapabilities();
		System.out.println(capabi.getBrowserName());
		System.out.println(capabi.getBrowserVersion());
		System.getProperties().list(System.out);
		System.out.println("OS NAME"+System.getProperty("os.name"));
		System.out.println("USER NAME"+System.getProperty("user.name"));
		System.out.println("OS VERSION"+System.getProperty("os.version"));
		System.out.println("JAVA VERSION"+System.getProperty("java.version"));
	}

}
