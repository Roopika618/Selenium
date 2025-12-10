package execute;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Home {
    WebDriver driver;

    public void fc() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.instagram.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("rsr55325");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys("Anbu45");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='loginForm']/div[1]/div[3]/button/div"))).click();

        // Wait for Reels button after login
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Reels']"))).click();

        // Example for like button
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@aria-label='Like']"))).click();
    }

    public static void main(String[] args) throws InterruptedException {
        Home fc = new Home();
        fc.fc();
    }
}