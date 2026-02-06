package pageObjects;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	protected WebDriver driver;  //class variable
    protected WebDriverWait wait; 
    
	// constructor

	public BasePage(WebDriver driver) // local variable
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	protected void waitForVisibility(WebElement element) {
	    wait.until(ExpectedConditions.visibilityOf(element));
	}

	protected void waitForClickable(WebElement element) {
	    wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	//Scroll element into view
	protected void scrollIntoView(WebElement element) {
	    ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
	}
	
	protected void scrollPageToTop() {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollTo(0,0);");
	}
	
	//Scroll any panel/div to top
	protected void scrollToTop(WebElement element) {
	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollTop = 0;", element);
	}
	//Scroll any panel/div to bottom 
	protected void scrollToBottom(WebElement element) {
	    ((JavascriptExecutor) driver)
	        .executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", element);
	}
	
	protected void clickElement(WebElement element) {
	    waitForClickable(element);
	    scrollIntoView(element);
	    ((JavascriptExecutor) driver)
	            .executeScript("arguments[0].click();", element);
	}
	
	protected void sendInput(WebElement element, String value) {
	    waitForVisibility(element);
	    scrollIntoView(element);

	    element.clear();
	    element.sendKeys(value);
	}
	
	protected void hoverOnElement(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));

			Actions actions = new Actions(driver);
			actions.moveToElement(element).perform();
		} catch (Exception e) {
			throw new RuntimeException("Unable to hover on element", e);
		}
	}
	
	protected WebElement getPlaceByIndex(int index) {
		return wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("(//*[@role='article']//a[@aria-label])[" + index + "]")));
	}
	
	//Suggestions
	protected void selectSuggestionUniversal(String value) {

		// Covers BOTH:
		// 1. Normal maps suggestions (jsaction='suggestion.select')
		// 2. Directions grid suggestions (role='row' inside role='grid')

		By locator = By.xpath("(" + "//div[@jsaction='suggestion.select']" + " | " + "//div[@role='row']"
				+ ")[contains(normalize-space(.),'" + value + "')]");

		WebElement suggestion = wait.until(ExpectedConditions.elementToBeClickable(locator));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", suggestion);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", suggestion);
	}
   
	// By id
	protected WebElement getById(String id) {
		return wait.until(ExpectedConditions.presenceOfElementLocated(By.id(id)));
	}
	
	//By name
	protected WebElement getByName(String name) {
		return wait.until(ExpectedConditions.presenceOfElementLocated(By.name(name)));
	}
    
	// By CSS Selector
	protected WebElement getByCss(String css) {
	    return wait.until(
	        ExpectedConditions.presenceOfElementLocated(By.cssSelector(css))
	    );
	}
	
	// By aria-label
	protected WebElement getByAriaLabel(String ariaLabel) {
		return wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@aria-label='" + ariaLabel + "']")));
	}

	// By role + visible text (button, tab, checkbox, etc.)
	protected WebElement getByRoleAndText(String role, String visibleText) {
		return wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//" + role + "[.//*[normalize-space(text())='" + visibleText + "']]")));
	}
	
	// By jsaction (exact match)
	protected WebElement getByJsAction(String jsAction) {
		return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@jsaction='" + jsAction + "']")));
	}
	
	// By placeholder
	protected WebElement getByPlaceholder(String placeholder) {
	    return wait.until(
	        ExpectedConditions.presenceOfElementLocated(
	            By.xpath("//*[@placeholder='" + placeholder + "']")
	        )
	    );
	}
	
	// By classname
	protected WebElement getByClassName(String className) {
		return wait.until(ExpectedConditions.presenceOfElementLocated(By.className(className)));
	}
	
	
	protected boolean waitUntilAriaCheckedEnabled(WebElement element) {
	    try {
	        return wait.until(driver ->
	                "true".equals(element.getAttribute("aria-checked")));
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	protected boolean waitUntilAriaPressed(WebElement element) {
	    try {
	        return wait.until(driver ->
	                "true".equals(element.getAttribute("aria-pressed")));
	    } catch (Exception e) {
	        return false;
	    }
	}
    
	protected boolean waitUntilAriaExpanded(WebElement element) {
	    try {
	        return wait.until(driver ->
	                "true".equals(element.getAttribute("aria-expanded")));
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	protected boolean waitUntilAriaCollapsed(WebElement element) {
	    try {
	        return wait.until(driver ->
	                "false".equals(element.getAttribute("aria-expanded")));
	    } catch (Exception e) {
	        return false;
	    }
	}
    
	
	
	
	
	
	
	
	
	
	
	
    

}
