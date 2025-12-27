package TestBase;

import Driver.DriverManager;
import PageBase.*;
import Utils.LoadData;
import Utils.ScreenShot;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import java.io.IOException;
import java.lang.reflect.Method;


@Listeners(Utils.Listeners.class)
public class E2E_Test {
    @Step("Set up the driver and navigating to home page")
    @BeforeTest
    public static void setUp() throws IOException {
        WebDriver driver = DriverManager.getInstance("chrome");
        LoginPage.navigateTologinpage(driver);
    }

    @Step("Successful login using valid username and password")
    @Test(priority = 1)
    public static void SuccessfulLoginTest(Method method) throws IOException {
        LoginPage.setUsername(LoadData.dataLoad("Correct_username"))
                .setPassword(LoadData.dataLoad("Correct_password"))
                .clickOnLoginButton()
                .validateSucessfulLogin();
        ScreenShot.takeScreenShot(method.getName());
    }

    @Step("adding items to cart")
    @Test(priority = 2)
    public static void addingItemsToCart(Method method) throws IOException {
        InventoryPage.addingBackpack()
                .addingOnesie()
                .clickOnCartButton()
                .validateSuccessfulAdding();
        ScreenShot.takeScreenShot(method.getName());

    }

    @Step("Click on checkout button to proceed with he order")
    @Test(priority = 3)
    public static void checkoutConfirmation(Method method) throws IOException {
        CartPage.clickOnCheckoutbutton()
                .validateSucessfulnavigationtoInfopage();
        ScreenShot.takeScreenShot(method.getName());

    }

    @Step("Set the user info to complete the order")
    @Test(priority = 4)
    public static void fillInfoPage(Method method) throws IOException {
        InfoPage.setFirstName("omar")
                .setLastName("barakat")
                .setPostalCode("123456")
                .clickOnContinueButton()
                .assertNavigationToOverviewPage();
        ScreenShot.takeScreenShot(method.getName());
    }

    @Step("click on the finish button to finish the order")
    @Test(priority = 5)
    public static void continueToCompletePage(Method method) throws IOException {
        OverViewPage.clickOnFinishButton()
                .validateNavigatingToCompletePage();
        ScreenShot.takeScreenShot(method.getName());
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