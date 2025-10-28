package utility;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShotUtils {

	public static void captureScressshot(WebDriver driver,String scenarioName) throws IOException
	{
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        scenarioName=scenarioName.replaceAll("[^a-zA-Z0_9]","_");
        						//test case id
        String Screenshotname=scenarioName+ " "+timeStamp +".jpg";
        
        String path="target/Screenshot/"+ Screenshotname;
		//TakesScreenshot ts = (TakesScreenshot) driver;
		File src=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File destFile=Paths.get(path).toFile();
		
		//FileHandler.copy(src, destFile);
		try {//alternative throws
		FileUtils.copyFile(src, destFile);
		}
		catch(IOException e)
		{
			System.err.println("failed to copy the Screenshot");
			e.printStackTrace();
		}
	}
}
