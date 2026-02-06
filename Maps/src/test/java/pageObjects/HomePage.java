package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	// constructor

		public HomePage(WebDriver driver) // local variable
		{
			super(driver);
		}
		
		/* ================== ACTION METHODS ================== */
		
		public void searchPlace(String search) {
			sendInput(getById("UGojuc"),"Pizza");
		}

		public void clickSearch() {
			clickElement(getByAriaLabel("Search"));
		}

		public void getDirections() {
			clickElement(getByAriaLabel("Directions"));
		}

		public void getRestaurants() {
			clickElement(getByRoleAndText("button","Restaurants"));
		}
		
		public void getHotels() {
			clickElement(getByRoleAndText("button","Hotels"));
		}
		
		public void hoverLayers() {
		    hoverOnElement(getByCss("button.yHc72.qk5Wte"));
		}
		
		public void tapDefaultLayer() {
			clickElement(getByRoleAndText("button","Default"));
		}
		
		public boolean IsDefaultLayerEnabled() {
			return waitUntilAriaCheckedEnabled(getByRoleAndText("button","Default"));
		}
		
		public void tapMore() {
			clickElement(getByRoleAndText("button","More"));
		}

		public void transitLayer() {
			clickElement(getByJsAction("layerswitcher.intent.transit"));
		}
		
		public boolean transitLayerIsEnabled() {
			return waitUntilAriaCheckedEnabled(getByAriaLabel("Show Transit"));
		}
		
		public void trafficLayer() {
			clickElement(getByJsAction("layerswitcher.intent.traffic"));
		}
		
		public boolean trafficLayerIsEnabled() {
			return waitUntilAriaCheckedEnabled(getByAriaLabel("Show traffic"));
		}
		
		public void bikingLayer() {
			clickElement(getByJsAction("layerswitcher.intent.bike"));
		}
		
		public void terrainLayer() {
			clickElement(getByJsAction("layerswitcher.intent.terrain"));
		}
		
		public boolean terrainLayerIsEnabled() {
			return waitUntilAriaCheckedEnabled(getByAriaLabel("Show terrain"));
		}
				
		public void streetviewLayer() {
			clickElement(getByJsAction("layerswitcher.intent.streetview"));
		}
		
		public boolean streetviewLayerIsEnabled() {
			return waitUntilAriaCheckedEnabled(getByAriaLabel("Show images"));
		}
		
		public void tapairquality() {
			clickElement(getByJsAction("layerswitcher.intent.air_quality"));
		}
		
		public boolean air_qualityLayerIsEnabled() {
			return waitUntilAriaCheckedEnabled(getByAriaLabel("Show Air Quality"));
		}
		
		public void tapwildfire() {
			clickElement(getByJsAction("layerswitcher.intent.wildfire"));
		}
		
		public boolean wildfireLayerIsEnabled() {
			return waitUntilAriaCheckedEnabled(getByAriaLabel("Show Wildfires"));
		}
		
		public void satelliteLayer() {
			clickElement(getByJsAction("layerswitcher.intent.satellite"));
		}
		
		public boolean satelliteLayerIsEnabled() {
			return waitUntilAriaCheckedEnabled(getByJsAction("layerswitcher.intent.satellite"));
		}
				
		public void closeLayers() {
			scrollToTop(getByCss("div.hdeJwf.pzaG1c"));
			clickElement(getByJsAction("layerswitcher.close"));
		}
		
		public void signIn() {
			clickElement(getByAriaLabel("Sign in"));			
		}
		
		public void setEmail(String email) {
			sendInput(getById("identifierId"),email);
			clickElement(getByRoleAndText("button","Next"));
		}
		
		public void setPassword(String pwd) {
			sendInput(getByName("Passwd"),pwd);
			clickElement(getByRoleAndText("button","Next"));
		}
	
		public void blueDotLocation() {
			clickElement(getById("sVuEFc"));
		}
		
		public boolean blueDotIsEnabled() {
			return waitUntilAriaPressed(getById("sVuEFc"));
		}
		


		
		
		

}
