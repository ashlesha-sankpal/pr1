package hooks;

import java.io.IOException;

import core.DriverTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utility.ScreenShotUtils;

public class coreHooks extends DriverTest {
	
	@Before //hooks
	public void launchBrowser()
	{
		super.setUP();
	}

	@After
	public void clearScenario(Scenario scenario) throws IOException
	{
		if(scenario.isFailed())
		{
		ScreenShotUtils.captureScressshot(driver,scenario.getName());
		}
		super.tearDown();
	}
	
}
