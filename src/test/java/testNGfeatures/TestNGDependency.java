package testNGfeatures;

import org.testng.annotations.Test;

public class TestNGDependency {

    @Test(priority=1) // priority defines execution order
    public void open(){
        System.out.println("Website Open");
    }
    
    @Test(dependsOnMethods = "open",priority=2)
    public void login(){
        System.out.println("Login");
        int x = 1/0;
        System.out.println(x);
    }

    @Test(dependsOnMethods = "login",priority=3) // if login method fail the corresponding dependent method will be skipped
    public void homePage(){
        System.out.println("Home Page");
    }

    @Test(dependsOnMethods = "login",priority=4)
    public void search(){
        System.out.println("Search Page");
    }

    @Test(dependsOnMethods = "open",priority=5)
    public void close(){
        System.out.println("Website Closed");
    }

}