package learn;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandlePopUp {

    public static void main(String[] args) throws InterruptedException{

		ChromeOptions options = new ChromeOptions();
		options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
		options.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		System.out.println("Website Opened");

		driver.findElement(By.name("proceed")).click();
		System.out.println("Button Clicked");

		Thread.sleep(1500);

		Alert alert = driver.switchTo().alert();
		System.out.println(alert.getText());
		Thread.sleep(1500);
		alert.accept();

		Thread.sleep(1500);
		driver.quit();
    }
}
