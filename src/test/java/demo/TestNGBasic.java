package demo;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGBasic {

    @BeforeSuite 
    public void setup(){
        System.out.println("Before Suite -- install chrome");
    }
    

    @BeforeTest 
    public void launchBrowser(){
        System.out.println("Before Test -- launch browser");
    }

    @BeforeClass
    public void enterURL(){
        System.out.println("Before Class -- enter url");
    }

    @BeforeMethod 
    public void login(){
        System.out.println("Before Method -- login");
    }

    @Test(groups="test1")
    public void test1(){
        System.out.println("Test Case 1");
    }

    @Test(groups="test1")
    public void test2(){
        System.out.println("Test Case 2");
    }

    @Test(groups="test2")
    public void test3(){
        System.out.println("Test Case 3");
    }

     @Test(groups="test2")
    public void test4(){
        System.out.println("Test Case 4");
    }

    @AfterMethod 
    public void logout(){
        System.out.println("After Method -- logout");
    }

    @AfterClass 
    public void testComplete(){
        System.out.println("After Class -- test complete");
    }

    @AfterTest 
    public void closeBrowser(){
        System.out.println("After Test -- close browser");
    }

    @AfterSuite 
    public void report(){
        System.out.println("After Suite -- test report");
    }

}
