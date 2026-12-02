package testNGfeatures;

import org.testng.annotations.Test;

public class HandleException {

    @Test(expectedExceptions=NumberFormatException.class) // We telling TestNG that if this exception comes do not mark the test case fail
    public void test(){                                   // We are expecting this exception to occur...
        String x = "100A";
        int i = Integer.parseInt(x); // It will throw NumberFormatException
        System.out.println(i);
    }

    @Test(timeOut=2000) // If this function does not complete in 2 secs it marked the test as failed
    public void infinetLoop(){
        for(;;){
            System.out.println("Test NG");
        }
    }

}
