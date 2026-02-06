package pageObjects;

import org.openqa.selenium.WebDriver;

public class PlacesheetPage extends BasePage{
	
	public PlacesheetPage(WebDriver driver) {
        super(driver);
    }
	
	/* ================== ACTION METHODS ================== */
	public void openPlacesheet() {
		sendInput(getById("UGojuc"),"Inorbit Mall");
		selectSuggestionUniversal("Inorbit Mall Gachibowli");
	}
	
	public void openOverviewTab() {
		waitForVisibility(getByRoleAndText("button","Overview"));
    }

    public void openMenuTab() {
    	clickElement(getByRoleAndText("button","Menu"));
    }

    public void openReviewsTab() {
    	clickElement(getByRoleAndText("button","Reviews"));
    }

    public void openAboutTab() {
    	clickElement(getByRoleAndText("button","About"));
    }
    
    public void openPricesTab() {
    	clickElement(getByRoleAndText("button","Prices"));
    }
    
    
}
