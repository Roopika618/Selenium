package execute;

import org.openqa.selenium.By;

public class Home4 extends Home {
	

	public static void main(String[] args) throws InterruptedException {
		Home4 g = new Home4();
		g.fc();

	}
	public void swditch() throws InterruptedException {
		driver.findElement(By.xpath("//div[contains(text(),'Switch')]"));
		Thread.sleep(2000);
		
	}

}
