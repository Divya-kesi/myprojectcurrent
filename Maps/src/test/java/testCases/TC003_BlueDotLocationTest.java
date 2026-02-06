package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.DirectionsPage;
import pageObjects.HomePage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC003_BlueDotLocationTest extends BaseClass{
	@Test(groups = {"Sanity", "Master"})
	public void verify_bluedotlocation() throws InterruptedException {
		logger.info("*** Starting TC003_BlueDotLocationTest ***");
		
		HomePage hp=new HomePage(driver);
		
		// Click the Blue Dot (But blue dot is getting enabled by default)
//		hp.blueDotLocation();

		// Verify it’s enabled
		Assert.assertTrue(hp.blueDotIsEnabled(), "Blue Dot was not enabled!");
		
		hp.getDirections();
		
		Thread.sleep(3000);
		DirectionsPage dp = new DirectionsPage(driver);
		//Start location: Your location
		dp.chooseStartingPoint("Your location");
		dp.chooseDestinationPoint("Cyber Towers");
		
		dp.selectDriveMode();
	    Assert.assertTrue(dp.isRouteLoaded());
		
	}


}
