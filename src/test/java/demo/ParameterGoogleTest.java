package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterGoogleTest {

    WebDriver driver;

    @Test 
    @Parameters({"url","str"})
    public void parametersTest(String url, String str) throws InterruptedException{
        ChromeOptions options = new ChromeOptions();
		options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
		options.addArguments("--start-maximized");
		driver = new ChromeDriver(options);
        driver.get(url);

        driver.findElement(By.xpath("//*[@id=\"ti6dpd\"]")).sendKeys(str+Keys.ENTER);

        Thread.sleep(2000);

        driver.quit();
    }

}
