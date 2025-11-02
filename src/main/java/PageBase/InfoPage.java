package PageBase;

import Utils.Assertions;
import Utils.ElementAction;
import Utils.LogsUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.bidi.log.Log;

public class InfoPage {

    //locators
    private static final By firstName = By.id("first-name");
    private static final By lastName = By.id("last-name");
    private static final By postalCode = By.id("postal-code");
    private static final By continueButton = By.id("continue");

    //actions
    @Step("Set first name")
    public static InfoPage setFirstName(String data) {
        ElementAction.sendKeys(firstName, data);
        LogsUtils.info("Setting the first name successfully");
        return new InfoPage();
    }

    @Step("Setting last name successfully")
    public InfoPage setLastName(String data) {
        ElementAction.sendKeys(lastName, data);
        LogsUtils.info("setting the last name successfully");
        return this;
    }

    @Step("Setting postal code successfully")
    public InfoPage setPostalCode(String data) {
        ElementAction.sendKeys(postalCode, data);
        LogsUtils.info("setting postal code successfully");
        return this;
    }

    @Step("click on continue button")
    public InfoPage clickOnContinueButton() {
        ElementAction.clickOnButton(continueButton);
        LogsUtils.info("click on continue button successfully");
        return this;
    }

    //validations
    public void assertNavigationToOverviewPage() {
        Assertions.assertUrl("https://www.saucedemo.com/checkout-step-two.html");
    }
}
