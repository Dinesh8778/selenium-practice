import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class App {

	public static void main(String[] args) throws InterruptedException {
		Scanner sc = new Scanner(System.in);

		ChromeOptions options = new ChromeOptions();

		// Brave browser location
		options.setBinary(
				"C:\\Users\\CSE LAB 1\\AppData\\Local\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");

		// Maximize browser
		options.addArguments("--start-maximized");

		// Launch Brave
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://automationexercise.com/");

		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")).click();
		Thread.sleep(2000);

		// SIGN UP FORM

		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[2]")).sendKeys("testuser");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]")).sendKeys("dinesh8778@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/button")).click();
		Thread.sleep(2000);

		// ACCOUNT INFORMATION FORM

		WebElement gender = driver.findElement(By.xpath("//*[@id=\"id_gender1\"]"));
		if(!gender.isSelected()){
			gender.click();
		}
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("testpassword");

		WebElement day = driver.findElement(By.xpath("//*[@id=\"days\"]"));
		Select daydropdown = new Select(day);
		daydropdown.selectByContainsVisibleText("16");

		WebElement month = driver.findElement(By.xpath("//*[@id=\"months\"]"));
		Select monthdropdown = new Select(month);
		monthdropdown.selectByContainsVisibleText("January");

		WebElement year = driver.findElement(By.xpath("//*[@id=\"years\"]"));
		Select yeardropdown = new Select(year);
		yeardropdown.selectByContainsVisibleText("1999");

		// Address Information Form

		driver.findElement(By.xpath("//*[@id=\"first_name\"]")).sendKeys("Dinesh");
		driver.findElement(By.xpath("//*[@id=\"last_name\"]")).sendKeys("Kumar");
		driver.findElement(By.xpath("//*[@id=\"company\"]")).sendKeys("VSBEC");
		driver.findElement(By.xpath("//*[@id=\"address1\"]")).sendKeys("Palayamkottai");
		driver.findElement(By.xpath("//*[@id=\"address2\"]")).sendKeys("TVL");

		WebElement country = driver.findElement(By.xpath("//*[@id=\"country\"]"));
		Select countrydropdown = new Select(country);
		countrydropdown.selectByContainsVisibleText("India");

		driver.findElement(By.xpath("//*[@id=\"state\"]")).sendKeys("Tamil Nadu");
		driver.findElement(By.xpath("//*[@id=\"city\"]")).sendKeys("Tirunelveli");
		driver.findElement(By.xpath("//*[@id=\"zipcode\"]")).sendKeys("627002");
		driver.findElement(By.xpath("//*[@id=\"mobile_number\"]")).sendKeys("9876543210");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/form/button")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();
		Thread.sleep(2000);


		sc.nextLine();
		driver.quit();

		sc.close();
	}

}
