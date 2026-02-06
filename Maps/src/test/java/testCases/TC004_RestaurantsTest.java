package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.PlacesheetPage;
import pageObjects.RestaurantsPage;
import testBase.BaseClass;

public class TC004_RestaurantsTest extends BaseClass{
	@Test(groups = {"Sanity", "Master"})
	public void verify_restaurant() throws InterruptedException {
		logger.info("*** Starting TC004_RestaurantsTest ***");

		HomePage hp=new HomePage(driver);
		hp.getRestaurants();
		
	    RestaurantsPage rp = new RestaurantsPage(driver);
	    rp.selectFirstRestaurant();
	    
	    PlacesheetPage place=new PlacesheetPage(driver);
	    place.openOverviewTab();
	    place.openMenuTab();
	    place.openReviewsTab();
	    place.openAboutTab();
  




	}
}

