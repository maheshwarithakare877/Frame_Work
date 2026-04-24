package utilities;

import factory.DriverFactory;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;

public class ScreenShortUtil
{
    public static String captureScreenshot(String testName)
    {
        String screenshotFolder= System.getProperty("user.dir")+"/reports/screenshort/";
        new File(screenshotFolder).mkdir();
         String fileName=testName+"_"+System.currentTimeMillis()+".png";

         String fullPath =screenshotFolder+fileName;
         try{
             TakesScreenshot ts =(TakesScreenshot) DriverFactory.getDriver();
             File src =ts.getScreenshotAs(OutputType.FILE);
             //full path of folder
             File dest =new File(fullPath);
             FileUtils.copyFile(src,dest);
         } catch (Exception e) {
             e.printStackTrace();
         }
         //return relative path foe extentRport attating on faild cases
         return "screenshort"+fileName;
    }
}
