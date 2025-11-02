package PageBase;

import Driver.DriverManager;
import Utils.Assertions;
import Utils.ElementAction;
import Utils.LogsUtils;
import Utils.Waits;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class OverViewPage {

    //locator

    private static final By finish =
            By.id("finish");

    //actions
    @Step("Click on finish button")
    public static OverViewPage clickOnFinishButton() {
        Waits.waitForElementClickable(DriverManager.getDriver(), finish);
        ElementAction.clickOnButton(finish);
        LogsUtils.info("clicking on finish button successfully");
        return new OverViewPage();
    }

    //validations
    @Step("Validating navigation to the complete order page successfully")
    public void validateNavigatingToCompletePage() {
        Assertions.assertUrl("https://www.saucedemo.com/checkout-complete.html");
        LogsUtils.info("Validating navigation to the complete order page successfully");
    }
}
