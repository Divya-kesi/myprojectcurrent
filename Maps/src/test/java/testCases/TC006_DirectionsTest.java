package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.DirectionsPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC006_DirectionsTest extends BaseClass {

	@Test(groups = {"Sanity", "Master"})
	public void fetchDirections() throws InterruptedException 
	{
		logger.info("*** Starting TC006_DirectionsTest ***");
		
		HomePage home=new HomePage(driver);
		home.getDirections();
		
		DirectionsPage dp = new DirectionsPage(driver); 
		dp.chooseStartingPoint("Cyber Towers");
		dp.chooseDestinationPoint("Inorbit Mall Cyberabad");
		
		// Drive
	    dp.selectDriveMode();
	    Assert.assertTrue(dp.isRouteLoaded());
	    Thread.sleep(3000);
     
	    //Two-wheeler
	    dp.selectBikeMode();
	    Assert.assertTrue(dp.isRouteLoaded());
	    Thread.sleep(3000);
	    
	    // Transit
	    dp.selectTransitMode();
	    Assert.assertTrue(dp.isRouteLoaded());
	    Thread.sleep(3000);

	    // Walk
	    dp.selectWalkMode();
	    Assert.assertTrue(dp.isRouteLoaded());
	    
	    dp.closeDirections();
	}	
	
}
