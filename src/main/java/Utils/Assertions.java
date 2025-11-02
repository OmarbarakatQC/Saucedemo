package Utils;

import Driver.DriverManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class Assertions {

    @Step("Assert the URL is matching")
    public static void assertUrl(String expected) {
        try {
            String actual = DriverManager.getDriver().getCurrentUrl();
            Assert.assertEquals(actual, expected);
        } catch (Exception e) {
            throw e;
        }
    }

    @Step("Assert the actual and expected outputs are same")
    public static void assertEquals(By locator, int expected) {
        int actual = Integer.parseInt(DriverManager.getDriver().
                findElement(locator).getText());
        Assert.assertEquals(actual, expected);
        LogsUtils.info("Asserting the expected and actual results are same");
    }

}



