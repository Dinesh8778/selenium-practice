package testNGfeatures;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionTestNG {

    SoftAssert softAssert = new SoftAssert();

    /*
        Soft Assert ignore all error and execute all statements
        and at last it will show error

        to display all error in softAssert we use assertAll() function to mark test case fail
        other wise it will mark the test case true irrespetive to the fails.

        Hard Assert will stop program if it get a false value
        Hard Assert is normal Assert class

        
    */

    @Test 
    public void test(){
        
        System.out.println("Open Browser");

        softAssert.assertTrue(false, "1");

        System.out.println("Search Amazon");
        System.out.println("Login");
        System.out.println("Search Product");
        
        softAssert.assertTrue(false,"2");

        System.out.println("Add to Cart");
        System.out.println("Add Shipping Address");
        System.out.println("Choose Payment Method");

        
        softAssert.assertTrue(false,"3");

        System.out.println("Confirm Purchase");
        System.out.println("Logout");
        System.out.println("Close Browser");

        softAssert.assertAll(); 

    }

}
