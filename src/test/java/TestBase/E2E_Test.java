package TestBase;

import Driver.DriverManager;
import PageBase.*;
import Utils.LoadData;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import java.io.IOException;

public class E2E_Test {
    @Step("Set up the driver and navigating to home page")
    @BeforeTest
    public static void setUp() throws IOException {
        WebDriver driver = DriverManager.getInstance("edge");
        LoginPage.navigateTologinpage(driver);
    }

    @Step("Successful login using valid username and password")
    @Test(priority = 1)
    public static void SuccessfulLoginTest() throws IOException {
        LoginPage.setUsername(LoadData.dataLoad("Correct_username"))
                .setPassword(LoadData.dataLoad("Correct_password"))
                .clickOnLoginButton()
                .validateSucessfulLogin();
    }

    @Step("adding items to cart")
    @Test(priority = 2)
    public static void addingItemsToCart() {
        InventoryPage.addingBackpack()
                .addingOnesie()
                .clickOnCartButton()
                .validateSuccessfulAdding();
    }

    @Step("Click on checkout button to proceed with he order")
    @Test(priority = 3)
    public static void checkoutConfirmation() {
        CartPage.clickOnCheckoutbutton()
                .validateSucessfulnavigationtoInfopage();
    }

    @Step("Set the user info to complete the order")
    @Test(priority = 4)
    public static void fillInfoPage() {
        InfoPage.setFirstName("omar")
                .setLastName("barakat")
                .setPostalCode("123456")
                .clickOnContinueButton()
                .assertNavigationToOverviewPage();
    }

    @Step("click on the finish button to finish the order")
    @Test(priority = 5)
    public static void continueToCompletePage() {
        OverViewPage.clickOnFinishButton()
                .validateNavigatingToCompletePage();
    }

    @Step("assert the completion of the order")
    @Test(priority = 6)
    public static void assertOrderCompletions() {
        CompletionPage.confirmOrderCompletion();
    }

    @Step("Closing the browser")
    @AfterTest
    public static void tearDown() {
        DriverManager.getDriver().quit();
    }

}