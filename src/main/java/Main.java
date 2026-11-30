import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
        // ChromeOptions options = new ChromeOptions();

        // // Brave browser location
        // options.setBinary(
        //     "C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe"
        // );

        // // Maximize browser
        // options.addArguments("--start-maximized");

        // // Launch Brave
        // WebDriver driver = new ChromeDriver(options);
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		System.out.println("Page opened");
		
		driver.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys("Dinesh");
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("dinesh@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"phone\"]")).sendKeys("8778991602");
		driver.findElement(By.xpath("//*[@id=\"textarea\"]")).sendKeys("palayamkottai,tirunelveli");
		WebElement radio = driver.findElement(By.xpath("//*[@id=\"male\"]"));
		if(!radio.isSelected()) {
			radio.click();
		}
		
		driver.findElement(By.xpath("//*[@id=\"sunday\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"monday\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"tuesday\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"wednesday\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"friday\"]")).click();
		
		WebElement dropdownelement = driver.findElement(By.xpath("//*[@id=\"country\"]"));
		Select dropdown = new Select(dropdownelement);
		dropdown.selectByContainsVisibleText("India");
		
		WebElement color = driver.findElement(By.xpath("//*[@id=\"colors\"]"));
		Select colour = new Select(color);
		colour.selectByContainsVisibleText("Green");
		
		WebElement animals = driver.findElement(By.xpath("//*[@id=\"animals\"]"));
		Select animal = new Select(animals);
		animal.selectByContainsVisibleText("Rabbit");
		
		System.out.println("Form filled successfully");
		System.out.println("Press enter to close the browser");
		sc.nextLine();
		
		driver.quit();
		sc.close();
	}

}
