package Utils;
import Driver.DriverManager;
import org.aspectj.util.FileUtil;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.io.IOException;

public class ScreenShot {

    public static void takeScreenShot (String method) throws IOException {
        File srcfile = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);
        FileUtil.copyFile(srcfile,new File("C:\\Users\\User\\IdeaProjects\\Saucedemo\\test-outputs\\ScreenShots\\"+method+".png"));
    }

}
