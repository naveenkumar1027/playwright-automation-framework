package dataprovider;

import org.testng.annotations.DataProvider;
import utilites.ConfigReader;

public class LoginDataProvider {

    @DataProvider(name = "invalidLoginData")
    public static Object[][] invalidLoginData() {
        return ConfigReader.invalidLoginData();
    }
}