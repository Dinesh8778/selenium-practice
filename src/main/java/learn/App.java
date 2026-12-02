package learn;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class App {

	static void continueShopping(WebDriver driver) { // HANDLE MODAL POPUP CONTINUE SHOPPING BUTTON
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement continueShopping = wait
				.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.close-modal")));
		continueShopping.click();
	}

	public static void main(String[] args) throws InterruptedException {
		Scanner sc = new Scanner(System.in);

		ChromeOptions options = new ChromeOptions();
		options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
		options.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://automationexercise.com/");
		System.out.println("Automation Exercise Website Opened");

		Thread.sleep(1500);

		driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")).click();
		Thread.sleep(1500);

		// SIGN UP FORM

		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[2]")).sendKeys("testuser");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]"))
				.sendKeys("dinesh8778@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/button")).click();
		System.out.println("Sign Up Form Submitted");
		Thread.sleep(1500);

		// ACCOUNT INFORMATION FORM

		WebElement gender = driver.findElement(By.xpath("//*[@id=\"id_gender1\"]"));
		if (!gender.isSelected()) {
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
		System.out.println("Address Information Form Submitted");
		Thread.sleep(1500);

		driver.navigate().refresh(); // OVERCOME LOAD OVERFLOW ERROR

		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();
		System.out.println("Account Created Successfully");
		Thread.sleep(1500);

		driver.navigate().refresh(); // OVERCOME LOAD OVERFLOW ERROR
		System.out.println("Home Page Displayed");
		Thread.sleep(1500);

		// ADD TO CART
		driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div[1]/div[27]/div/div[1]/div[1]/a")).click();
		continueShopping(driver);
		System.out.println("Product 1 Added to Cart");

		driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div[1]/div[25]/div/div[1]/div[1]/a")).click();
		continueShopping(driver);
		System.out.println("Product 2 Added to Cart");

		driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div[1]/div[28]/div/div[1]/div[1]/a")).click();
		continueShopping(driver);
		System.out.println("Product 3 Added to Cart");

		// VIEW CART
		driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[3]/a")).click();
		System.out.println("Cart Page Displayed");
		Thread.sleep(1500);
		
		driver.findElement(By.xpath("//*[@id=\"do_action\"]/div[1]/div/div/a")).click();
		Thread.sleep(1500);

		driver.findElement(By.xpath("//*[@id=\"ordermsg\"]/textarea")).sendKeys("Please deliver the products as soon as possible.");
		String amount = driver.findElement(By.className("cart_total_price")).getText();
		driver.findElement(By.xpath("//*[@id=\"cart_items\"]/div/div[7]/a")).click();
		Thread.sleep(1500);

		// PAYMENT FORM
		driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[1]/div/input")).sendKeys("Dinesh Kumar");
		driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[2]/div/input")).sendKeys("4134 2003 6664 6153");
		driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[3]/div[1]/input")).sendKeys("867");
		driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[3]/div[2]/input")).sendKeys("06");
		driver.findElement(By.xpath("//*[@id=\"payment-form\"]/div[3]/div[3]/input")).sendKeys("2029");
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		System.out.println("Payment Form Submitted");
		Thread.sleep(1500);
		System.out.println("Order Placed Successfully");
		System.out.println("Order Amount: " + amount);
		System.out.println("Thanks for shopping with us!");

		// NEXT STEPS
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();

		// ACCOUNT DELETION
		driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[5]/a")).click();
		System.out.println("Account Deletion Page Displayed");
		Thread.sleep(1500);
		driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();
		Thread.sleep(1500);
		driver.navigate().refresh(); // OVERCOME LOAD OVERFLOW ERROR
		System.out.println("Account Deleted Successfully");
		System.out.println("Program Completed Successfully");

		// System.out.println("Press Enter to Exit");
		// sc.nextLine();
		driver.quit();
		driver.close();

		sc.close();
	}

}
