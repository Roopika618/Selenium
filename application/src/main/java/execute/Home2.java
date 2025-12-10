package execute;


import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

public class Home2 extends Home {

	public static void main(String[] args) throws InterruptedException {
		Home2 h= new Home2();
		h.fc();
		h.searchUser("roopi_kannan");
	}
	public void searchUser(String user) throws InterruptedException {
		
		WebElement searchBox = driver.findElement(By.xpath("//*[@id=\"mount_0_0_gy\"]/div/div/div[2]/div/div/div[1]/div[1]/div[2]/div/div/div/div/div[2]/div[6]/div/span/div/a/div/div[1]/div/div[1]/svg"));
		Thread.sleep(2000);
		searchBox.sendKeys(user);
		Thread.sleep(2000);
		System.out.println("success");

	}

}
