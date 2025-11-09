package Utils;

import Driver.DriverManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;


public class ElementAction {

    @Step("A data have been sent to a locator")
    public static void sendKeys(By locator, String data) {
        try {
            Waits.waitForElementClickable(DriverManager.getDriver(), locator);
            DriverManager.getDriver().findElement(locator).sendKeys(data);
            LogsUtils.info("Data have been sent to the locator successfully");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        LogsUtils.info("Data have not been sent to the locator successfully");
    }

    @Step("Clicking on an element have been done")
    public static void clickOnButton(By locator) {
        try {
            Waits.waitForElementClickable(DriverManager.getDriver(), locator);
            DriverManager.getDriver().findElement(locator).click();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        LogsUtils.info("clicking on an element was not done successfully");
    }


}
