package testNGfeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGValidation {

    WebDriver driver;

    @BeforeMethod
    public void setup(){
        ChromeOptions options = new ChromeOptions();
		options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
		options.addArguments("--start-maximized");
		driver = new ChromeDriver(options);
        driver.get("https://google.com/");
    }

    @Test
    public void getTitleTrue(){
        String title = driver.getTitle();
        System.out.println("Title : " + title);
        
        Assert.assertEquals(title, "Google");
    }

    @Test
    public void getTitleFalse(){
        String title = driver.getTitle();
        System.out.println("Title : " + title);

        Assert.assertEquals(title, "Google123", "Title Mismatch...");
    }

    @Test
    public void logoDisplayed(){
        boolean b = driver.findElement(By.xpath("//*[@id=\"sI1XGe\"]/div[1]")).isDisplayed();

        Assert.assertTrue(b);
    }

    @AfterMethod
    public void exit(){
        driver.quit();
    }
}
