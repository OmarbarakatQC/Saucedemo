package PageBase;

import Utils.Assertions;
import Utils.ElementAction;
import Utils.LoadData;
import Utils.LogsUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class LoginPage {

    //locators
    private static final By Username = By.id("user-name");
    private static final By password = By.id("password");
    private static final By loginButton = By.id("login-button");


    //actions
    @Step("Navigating to login page")
    public static void navigateTologinpage(WebDriver driver) throws IOException {
        driver.navigate().to(LoadData.dataLoad("BaseURL"));
        LogsUtils.info("navigating to login page successfully");
    }

    @Step("setting the username")
    public static LoginPage setUsername(String data) {
        ElementAction.sendKeys(Username, data);
        LogsUtils.info("setting the username with the :" + data);
        return new LoginPage();
    }

    @Step("setting the password")
    public LoginPage setPassword(String data) {
        ElementAction.sendKeys(password, data);
        LogsUtils.info("the password was added successfully :" + data);
        return this;
    }

    @Step("clicking on the login button")
    public LoginPage clickOnLoginButton() {
        ElementAction.clickOnButton(loginButton);
        LogsUtils.info("clicking on the login button successfully ");
        return this;
    }

    //validations
    @Step("assert successful login")
    public LoginPage validateSucessfulLogin() {
        Assertions.assertUrl("https://www.saucedemo.com/inventory.html");
        LogsUtils.info("the actual URL was found same as Expected URL");
        return this;
    }

}
