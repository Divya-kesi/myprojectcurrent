package pageObjects;

import org.openqa.selenium.WebDriver;

public class HotelsPage extends BasePage {
	
	public HotelsPage(WebDriver driver) {
        super(driver);
    }
	
	/* ================== ACTION METHODS ================== */
	
	 public void selectFirstHotel() {
	    	clickElement(getPlaceByIndex(1));
	    }

}
