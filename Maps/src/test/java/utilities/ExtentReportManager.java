package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

//This class contains all Data Provider methods
public class ExtentReportManager implements ITestListener {
	public ExtentSparkReporter sparkReporter;  //global class variables
	public ExtentReports extent;
	public ExtentTest test;
	
	String repName;
	
	public void onStart(ITestContext testContext)
	{
		/*
		//Create Date Time Stamp  //mtd1
		 SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		 Date dt = new Date();
		 String currentdatetimestamp=df.format(dt);  // returns date in String format
		 */
		
		//mtd2
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());  //datetimestamp
		
		repName = "Test-Report-" + timeStamp + ".html" ;  // Report name
		
		sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName); //Specify location of the report
		
		sparkReporter.config().setDocumentTitle("Google Maps Automation Report");  //Title of report
		sparkReporter.config().setReportName("Google Maps Functional Testing");   //name of report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Application", "Google Maps");  //Hardcoded
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "Customers");
		
		extent.setSystemInfo("User Name", System.getProperty("user.name"));  //dynamic data
		extent.setSystemInfo("Environment", "QA");  //Hardcoded
		
		String os = testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Opearting System", os);  //Dynamic data
		
		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);  //Dynamic data
		
		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty())
		{
			extent.setSystemInfo("Groups", includedGroups.toString() );
		}	 	 
	}
	
	public void onTestSuccess(ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());  //to display groups in report
		test.log(Status.PASS, result.getName()+ " got successfully executed");
	}
	
	public void onTestFailure(ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());  //display groups in report test case wise
		test.log(Status.FAIL, result.getName() + " got failed");
		
		test.log(Status.INFO, result.getThrowable().getMessage());  //to display error msg in report
		
		try {
		String imgpath = new BaseClass().captureScreen(result.getName());  
		test.addScreenCaptureFromPath(imgpath);  //attach screenshot to report
		}
		catch(Exception e1)
		{
			e1.printStackTrace();  //capture the exception
		}		
	}
	
	public void onTestSkipped(ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName() + " got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());  //msg why it got skipped
	}
	
	public void onFinish(ITestContext testContext)
	{
		extent.flush(); //this method will consolidate all the information from the report. And finally it will generate report.
		
		//automatically open report after generated (optional) 
		String pathOfExtentReport = System.getProperty("user.dir") + "\\reports\\" + repName;
		File extentReport = new File(pathOfExtentReport);  //extent report file
		
		try
		{
			Desktop.getDesktop().browse(extentReport.toURI());
		}
		catch(IOException e1)
		{
			e1.printStackTrace();
		}
		
		//Automatically send report to Team members when report is generated.(optional)
//		try
//		{
//			URL url = new URL("file:///" + System.getProperty("user.dir") + "\\reports\\" + repName);  // convert to URL format
//			
//			//create the email message
//			ImageHtmlEmail email = new ImageHtmlEmail();
//			email.setDataSourceResolver(new DataSourceUrlResolver(url));
//			email.setHostName("smtp.googlemail.com");
//			email.setSmtpPort(465);
//			email.setAuthenticator(new DefaultAuthenticator("lavanyakesireddy12@gmail.com", "password"));
//			email.setSSLOnConnect(true);
//			email.setFrom("lavanyakesireddy12@gmail.com"); //Sender
//			email.setSubject("Test Results");
//			email.setMsg("Please find attached Report ....");
//			email.addTo("divyakesireddy9@gmail.com");  //Receiver
//			email.attach(url,"extent report", "please check report..");
//			email.send(); //send the email			
//		}
//		catch(Exception e)
//		{
//			e.printStackTrace();
//		}
		
	}


}
