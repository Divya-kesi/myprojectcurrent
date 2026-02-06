package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.HotelsPage;
import pageObjects.PlacesheetPage;
import testBase.BaseClass;

public class TC005_HotelsTest extends BaseClass{
	@Test(groups = {"Sanity", "Master"})
	public void verify_hotels() throws InterruptedException {
		logger.info("*** Starting TC005_HotelsTest ***");
		
		HomePage home=new HomePage(driver);
		home.getHotels();
		
		HotelsPage hp=new HotelsPage(driver);
		hp.selectFirstHotel();
		
		PlacesheetPage place=new PlacesheetPage(driver);
		place.openOverviewTab();
		Thread.sleep(2000);
		place.openPricesTab();
		Thread.sleep(2000);
		place.openReviewsTab();
		Thread.sleep(2000);
		place.openAboutTab();
	
	

}
}
