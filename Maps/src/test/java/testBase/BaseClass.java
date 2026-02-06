package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	public static WebDriver driver; // Global class variable
	public Logger logger; // Global class variable //Log4j
	public Properties p; // Global class variable //Properties class variable

	@BeforeClass(groups = { "sanity", "regression", "master", "datadriven" })
	@Parameters({ "os", "browser" })
	public void setup(String os, String br) throws IOException {

		// Loading config.properties file
		FileReader file = new FileReader(".//src/test/resources/config.properties");
		p = new Properties(); // Object of Property class
		p.load(file); // load the properties file

		logger = LogManager.getLogger(this.getClass()); // Log4j2 configuration

		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
//			String huburl = "http://localhost:4444/wd/hub";

			DesiredCapabilities capabilities = new DesiredCapabilities();

			// os
			if (os.equalsIgnoreCase("Windows")) {
				capabilities.setPlatform(Platform.WIN10);
			} else if (os.equalsIgnoreCase("Linux")) {
				capabilities.setPlatform(Platform.LINUX);
			} else if (os.equalsIgnoreCase("Mac")) {
				capabilities.setPlatform(Platform.MAC);
			} else {
				System.out.println("no matching os");
				return; // returns means automatically exit.
			}

			// Browser
			switch (br.toLowerCase()) {
			case "chrome":
				capabilities.setBrowserName("chrome");
				break;
			case "edge":
				capabilities.setBrowserName("MicrosoftEdge");
				break;
			case "firefox":
				capabilities.setBrowserName("firefox");
				break;
			default:
				System.out.println("no matching browser");
				return;
			}

			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);
		}

		if (p.getProperty("execution_env").equalsIgnoreCase("local")) {
			switch (br.toLowerCase()) {
			case "chrome":

			    ChromeOptions options = new ChromeOptions();
			 // This blocks the pop-up by disabling the feature
			    options.addArguments("--disable-notifications");
			    options.addArguments("--disable-geolocation");
			    driver = new ChromeDriver(options);
			    break;

		    case "edge":
		        driver = new EdgeDriver();
		        break;

		    case "firefox":
		        driver = new FirefoxDriver();
		        break;

		    default:
		        System.out.println("Invalid browser name..");
		        return;
		    }

		}

//		driver.manage().deleteAllCookies(); // It will delete all the cookies from the web page.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(p.getProperty("appURL")); // reading url from properties file
		driver.manage().window().maximize();
	}

	@AfterClass(groups = { "sanity", "regression", "master", "datadriven" })
	public void tearDown() {
		driver.quit();
	}

	public String captureScreen(String tname) {
		String timestamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timestamp;
		File targetFile = new File(targetFilePath);

		sourceFile.renameTo(targetFile); // copy source file to target file

		return targetFilePath;
	}

}
