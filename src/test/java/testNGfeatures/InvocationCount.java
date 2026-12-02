package testNGfeatures;

import org.testng.annotations.Test;

public class InvocationCount {


    @Test(invocationCount=10) // it is used to run same testcase multiple times
    public void sum(){
        int a = 10;
        int b = 30;
        int c = a+b;
        System.out.println("Sum = "+c);
    }

}
