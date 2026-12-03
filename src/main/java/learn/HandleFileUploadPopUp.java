package learn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandleFileUploadPopUp {

    public static void main(String[] args) throws InterruptedException{

		ChromeOptions options = new ChromeOptions();
		options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
		options.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://testautomationpractice.blogspot.com/");

        driver.findElement(By.xpath("//*[@id=\"singleFileInput\"]")).sendKeys("C:\\Users\\CSE LAB 1\\Documents\\CCE.py");
        driver.findElement(By.xpath("//*[@id=\"singleFileInput\"]")).sendKeys("C:\\Users\\CSE LAB 1\\Documents\\CCE.py");

        Thread.sleep(2000);

        driver.findElement(By.xpath("//*[@id=\"singleFileForm\"]/button")).click();
        Thread.sleep(2000);

        WebElement successElement = driver.findElement(By.id("singleFileStatus"));
        if(successElement.isDisplayed()){
            System.out.print("Upload Success");
        } else {
            System.out.println("Upoload Dismiss");
        }

    
        driver.findElement(By.xpath("//*[@id=\"multipleFilesInput\"]")).sendKeys("C:\\Users\\CSE LAB 1\\Documents\\CCE.py\n"+"C:\\Users\\CSE LAB 1\\Documents\\csbs.py");
        

        Thread.sleep(2000);
        driver.quit();
    }
}
