package core;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import config.ConfigReader;
import config.EnvironmentConfig;

public class DriverTest {

	public static WebDriver driver;
	public static EnvironmentConfig envconfig;
	
	//launch browser
	public void setUP()
	{
		envconfig=ConfigReader.getActiveEnvironment();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String baseUrl=envconfig.getBaseURL();
		driver.get(baseUrl);
	}
	
	//close browser /endSession/end Browser
	public void tearDown()
	{
		if(driver != null)
		{
			driver.quit();
		}
	
	}
}
