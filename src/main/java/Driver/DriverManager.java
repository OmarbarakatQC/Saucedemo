package Driver;

import Utils.LogsUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

import static org.testng.AssertJUnit.fail;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    private DriverManager() {
        super();
    }

    @Step("Setting the driver")
    public static void setDriver(WebDriver driver) {
        driverThreadLocal.set(driver);
        LogsUtils.info("setting the driver");
    }

    @Step("get the driver")
    public static WebDriver getDriver() {
        LogsUtils.info("get the driver with the selected browser");
        if (driverThreadLocal.get() == null) {
            fail("driver is null ");
        }
        return driverThreadLocal.get();
    }

    @Step("Get an instant driver")
    public static WebDriver getInstance(String Browsername) {
        WebDriver driver = BrowserFactory.getBrowser(Browsername);
        setDriver(driver);
        LogsUtils.info("get an instant version of the Driver");
        return getDriver();
    }
}
