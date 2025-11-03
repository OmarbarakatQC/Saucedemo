package PageBase;

import Utils.Assertions;
import Utils.ElementAction;
import Utils.LogsUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;


public class InventoryPage {

    //locators
    private static final By backpack = By.id("add-to-cart-sauce-labs-backpack");
    private static final By onesie = By.id("add-to-cart-sauce-labs-onesie");
    private static final By shopingCartButton =
            By.xpath("//a[@class='shopping_cart_link']");
    private static final By shopingCartBadge =
            By.xpath("//span[@class='shopping_cart_badge']");

    //actions
    @Step("Adding backpack to the cart")
    public static InventoryPage addingBackpack() {
        ElementAction.clickOnButton(backpack);
        LogsUtils.info("Adding backpack to the cart successfully");
        return new InventoryPage();
    }

    @Step("Adding onesie product to the cart successfully")
    public InventoryPage addingOnesie() {
        ElementAction.clickOnButton(onesie);
        LogsUtils.info("Adding onesie product to the cart successfully");
        return this;
    }

    @Step("Click on cart button")
    public InventoryPage clickOnCartButton() {
        ElementAction.clickOnButton(shopingCartButton);
        LogsUtils.info("Clicking on cart button successfully");
        return this;
    }

    //validations
    @Step("Validate successful adding of the items into the cart")
    public void validateSuccessfulAdding() {
        Assertions.assertEquals(shopingCartBadge, 2);
        LogsUtils.info("Validating successful adding of the items into the cart");
    }
}
