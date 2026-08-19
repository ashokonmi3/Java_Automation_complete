package javaautomation_02_selenium;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/* ============================================================
   PROGRAM 17: LOGGING USING LOG4J

   DEFINITION:

   Logging is the process of recording information about
   application or test execution.

   Logging is useful for:
   - Tracking execution flow
   - Debugging failures
   - Recording important events
   - Understanding where a test failed
   - Saving execution information for future analysis

   LOG LEVELS:

   TRACE -> Very detailed execution information
   DEBUG -> Information useful for debugging
   INFO  -> General execution information
   WARN  -> Warning or potentially harmful situation
   ERROR -> Error occurred but execution may continue
   FATAL -> Very serious error; application may stop

   LOG LEVEL ORDER:

   TRACE < DEBUG < INFO < WARN < ERROR < FATAL

   ============================================================ */

//public class SEL_17_Logging {
//
//	// Create Logger object for this class
//	static Logger log = Logger.getLogger(SEL_17_Logging.class);
//
//	public static void main(String[] args) {
//
//		// Configure Log4j using the properties file
////		PropertyConfigurator
////				.configure("C:\\My\\users\\eclipse-workspace\\Selenium\\src\\Resource\\log4j-html.properties");
//
//		// TRACE - provides very detailed execution information
//		log.trace("This is a TRACE message");
//
//		// DEBUG - useful information for debugging the application
//		log.debug("This is a DEBUG message");
//
//		// INFO - provides general information about execution
//		log.info("This is an INFO message");
//
//		// WARN - indicates a possible problem
//		log.warn("This is a WARN message");
//
//		// ERROR - indicates an error during execution
//		log.error("This is an ERROR message");
//
//		// FATAL - indicates a very serious error
//		log.fatal("This is a FATAL message");
//
//		// Normal Java console output
//		System.out.println("Program execution completed");
//	}
//}

/*   ============================================================ */

public class SEL_17_Logging {

	// Create Logger object for the current class
	static Logger log = Logger.getLogger(SEL_17_Logging.class);

	public static void main(String[] args) {

		WebDriver driver = null;

		try {

			// --------------------------------------------------------
			// START TEST
			// --------------------------------------------------------

			log.info("========== Test Execution Started ==========");

			// --------------------------------------------------------
			// LAUNCH BROWSER
			// --------------------------------------------------------

			driver = new ChromeDriver();

			log.info("Chrome browser launched successfully.");

			// --------------------------------------------------------
			// OPEN APPLICATION
			// --------------------------------------------------------

			driver.get("https://www.saucedemo.com/");

			log.info("Application opened successfully.");

			log.debug("Current URL: " + driver.getCurrentUrl());

			log.trace("Page Title: " + driver.getTitle());

			// --------------------------------------------------------
			// ENTER USERNAME
			// --------------------------------------------------------

			WebElement username = driver.findElement(By.id("user-name"));

			username.sendKeys("standard_user");

			log.info("Username entered successfully.");

			log.debug("Username locator used: id=user-name");

			// --------------------------------------------------------
			// ENTER PASSWORD
			// --------------------------------------------------------

			WebElement password = driver.findElement(By.id("password"));

			password.sendKeys("secret_sauce");

			log.info("Password entered successfully.");

			// Never print actual password in logs
			log.debug("Password field populated successfully.");

			// --------------------------------------------------------
			// CLICK LOGIN BUTTON
			// --------------------------------------------------------

			WebElement loginButton = driver.findElement(By.id("login-button"));

			loginButton.click();

			log.info("Login button clicked.");

			// --------------------------------------------------------
			// VALIDATE LOGIN
			// --------------------------------------------------------

			String actualUrl = driver.getCurrentUrl();

			log.debug("URL after login: " + actualUrl);

			if (actualUrl.contains("inventory")) {

				log.info("Login successful.");

				log.info("Test case PASSED.");

			} else {

				log.error("Login failed.");

				log.error("Expected inventory page was not displayed.");
			}

			// --------------------------------------------------------
			// VERIFY PRODUCT PAGE
			// --------------------------------------------------------

			WebElement productTitle = driver.findElement(By.className("title"));

			String title = productTitle.getText();

			log.debug("Product page heading: " + title);

			if (title.equals("Products")) {

				log.info("Products page displayed successfully.");

			} else {

				log.warn("Products page heading is different than expected.");
			}

		} catch (Exception e) {

			// --------------------------------------------------------
			// HANDLE UNEXPECTED ERROR
			// --------------------------------------------------------

			log.error("Unexpected error occurred during test execution.");

			log.error("Error Message: " + e.getMessage());

			log.fatal("Test execution could not continue.");

		} finally {

			// --------------------------------------------------------
			// CLOSE BROWSER
			// --------------------------------------------------------

			if (driver != null) {

				driver.quit();

				log.info("Browser closed successfully.");
			}

			log.info("========== Test Execution Completed ==========");
		}
	}
}