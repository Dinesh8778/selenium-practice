package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GoogleTest {
    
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
    public void getTitle(){
        String title = driver.getTitle();
        System.out.println("Title : " + title);
    }

    @Test
    public void logoDisplayed(){
        if(driver.findElement(By.xpath("//*[@id=\"sI1XGe\"]/div[1]")).isDisplayed()){
            System.out.println("Logo Displayed");
        }
    }


    @AfterMethod
    public void exit(){
        driver.quit();
    }
}
