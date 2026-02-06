package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebElement;

public class RestaurantsPage extends BasePage {

    public RestaurantsPage(WebDriver driver) {
        super(driver);
    }

    /* ================== ACTION METHODS ================== */

    public void selectFirstRestaurant() {
    	clickElement(getPlaceByIndex(1));
    }
}
