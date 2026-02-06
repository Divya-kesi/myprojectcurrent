package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DirectionsPage extends BasePage {
	
	public DirectionsPage(WebDriver driver)
	{
		super(driver);		
	}
	
	/* ================== ACTION METHODS ================== */
	
	public void chooseStartingPoint(String location) {
		sendInput(getByPlaceholder("Choose starting point, or click on the map..."),location);
		selectSuggestionUniversal(location);
	}
	
	public void chooseDestinationPoint(String location) {
		sendInput(getByPlaceholder("Choose destination, or click on the map..."),location);
		selectSuggestionUniversal(location);
	}
	
	public void selectDriveMode() {
    	clickElement(getByAriaLabel("Driving"));
    	waitUntilAriaCheckedEnabled(getByAriaLabel("Driving"));  // Driving route is displayed.
    }

    public void selectBikeMode() {
    	clickElement(getByAriaLabel("Two-wheeler"));
    	waitUntilAriaCheckedEnabled(getByAriaLabel("Two-wheeler"));
    }

    public void selectTransitMode() {
    	clickElement(getByAriaLabel("Transit"));
    	waitUntilAriaCheckedEnabled(getByAriaLabel("Transit"));
    }
    
    public void selectWalkMode() {
    	clickElement(getByAriaLabel("Walking"));
    	waitUntilAriaCheckedEnabled(getByAriaLabel("Walking"));
    }
    
    public void closeDirections() {
    	clickElement(getByAriaLabel("Close directions"));
    }
    
 // Validation — route loaded in any mode
    public boolean isRouteLoaded() {
        return driver.findElements(
                By.xpath("//div[contains(text(),'min')]")
        ).size() > 0;
    }

}
