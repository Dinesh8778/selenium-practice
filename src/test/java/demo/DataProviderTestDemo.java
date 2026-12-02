package demo;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTestDemo {

    @DataProvider(name = "loginData")
    public String[][] getLoginData() {

        return new String[][] {
            {"standard_user", "secret_sauce"},
            {"invalid_user", "secret_sauce"},
            {"standard_user", "wrong_password"},
            {"", ""}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        System.out.println("Login test executed");
        System.out.println("----------------------");
    }
}
