package dataprovider;

import org.testng.annotations.DataProvider;
import utils.ConfigReader;

public class LoginDataProvider {

    @DataProvider(name = "invalidLoginData")
    public static Object[][] invalidLoginData() {
        return ConfigReader.invalidLoginData();
    }
}