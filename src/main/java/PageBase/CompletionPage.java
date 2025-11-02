package PageBase;

import Driver.DriverManager;
import Utils.LogsUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class CompletionPage {

    // locator
    private static final By confirmationMessage =
            By.xpath("//h2[@class='complete-header']");


    // actions
    @Step("confirm if the order is placed successfully")
    public static void confirmOrderCompletion() {
        String actual = DriverManager.getDriver().findElement(confirmationMessage).getText();
        Assert.assertEquals(actual, "Thank you for your order!");
        LogsUtils.info("confirming finishing the order successfully");
    }
}
