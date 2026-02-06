package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBase.BaseClass;

public class TC002_LayersTest extends BaseClass{
	@Test(groups = {"Sanity", "Master"})
	public void verify_layers() throws InterruptedException {

		logger.info("*** Starting TC002_LayersTest ***");

		HomePage hp = new HomePage(driver);

		//Verify Layers button visible
		hp.hoverLayers();
		Assert.assertTrue(hp.IsDefaultLayerEnabled(), "Default layer is NOT enabled");

		//Open More
		hp.tapMore();

		//Enable Transit layer
		hp.transitLayer();
		Assert.assertTrue(hp.transitLayerIsEnabled(), "Transit layer is NOT enabled");

		//Enable Traffic layer
		hp.trafficLayer();
		Assert.assertTrue(hp.trafficLayerIsEnabled(), "Traffic layer is NOT enabled");
		
		//Enable wildfire layer
		hp.tapwildfire();
		Assert.assertTrue(hp.wildfireLayerIsEnabled(), "Wildfire layer is NOT enabled");
		
		//Enable Air Quality
		hp.tapairquality();
		Assert.assertTrue(hp.air_qualityLayerIsEnabled(), "AirQuality layer is NOT enabled");
		
		// Enable Street view
		hp.streetviewLayer();
		Assert.assertTrue(hp.streetviewLayerIsEnabled(), "Street view layer is NOT enabled");
		
		//Enable Terrain layer
		hp.terrainLayer();
		Assert.assertTrue(hp.terrainLayerIsEnabled(), "Terrain layer is NOT enabled");
		
		//Enable Satellite layer
		hp.satelliteLayer();
		Assert.assertTrue(hp.satelliteLayerIsEnabled(), "Satellite layer is NOT enabled");
		
		//Enable Default Layer
		hp.tapDefaultLayer();
		Assert.assertTrue(hp.IsDefaultLayerEnabled(), "Default layer is NOT enabled");
		
		// Optional cleanup
		hp.closeLayers();

		logger.info("*** Finished TC002_LayersTest ***");
	}

}
