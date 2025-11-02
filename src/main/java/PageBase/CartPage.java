package PageBase;

import Utils.Assertions;
import Utils.ElementAction;
import Utils.LogsUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CartPage {

    //locators

    private static final By checkOutButon = By.id("checkout");

    //actions
    @Step("Click on Checkout button")
    public static CartPage clickOnCheckoutbutton() {
        ElementAction.clickOnButton(checkOutButon);
        LogsUtils.info("click on Checkout button successfully");
        return new CartPage();
    }

    //validations
    @Step("Validate navigating to Info page successfully")
    public void validateSucessfulnavigationtoInfopage() {
        Assertions.assertUrl("https://www.saucedemo.com/checkout-step-one.html");
        LogsUtils.info("navigating to Info page successfully");
    }

}
