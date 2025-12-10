package execute;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Home3 extends Home{

	public static void main(String[] args) throws InterruptedException {
		Home3 g = new Home3();
		g.fc();

	}
	public void gt() throws InterruptedException {
		WebElement fr = driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div[1]/div[1]/div[2]/div/div/div/div/div[2]/div[4]/span/div/a/div/div[1]/div/div/svg/path"));
		fr.click();
		Thread.sleep(2000);
		WebElement dri = driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div[1]/div[1]/div[1]/section/main/div[1]/div[2]/div/div/div[2]/div[1]/span/div/div/div/span/svg"));
	    dri.click();
		Thread.sleep(2000);
	}

}
