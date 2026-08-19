package javaautomation_02_selenium;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

//public class SEL_18_Propertyfile {
//	public static void main(String[] args) throws IOException, InterruptedException {
//		// 1. Create a property file with data
//		// 2. Create an input stream from property file
//		// 3. Create an property object
//		// 4. Load the input stream from property using load function
//		// 5. Getproperty function will return the property want to read
//		//
//
//		// create file input stream object for the properties file
//		FileInputStream fis = new FileInputStream(
//				"D:\\Study\\Java_Automation_git\\Selenium_Learning\\learning\\src\\main\\java\\selenium\\learning\\config.properties");
//		// create Properties class object to access properties file
//		Properties prop = new Properties();
//		// load the properties file
//		prop.load(fis);
//		// get the property of "url" using getProperty()
//		String url = prop.getProperty("url");
//		String user = prop.getProperty("user");
//		System.out.println(user);
//		// get the property of "url" using get()
//		String pass = prop.getProperty("password");
//		System.out.println(pass);
//		WebDriver driver = new ChromeDriver();
//		driver.get(url);
//		Thread.sleep(2000);
//		driver.findElement(By.name("username")).sendKeys(user);
//		Thread.sleep(2000);
//		driver.findElement(By.name("password")).sendKeys(pass);
//		Thread.sleep(2000);
//		driver.quit();
//	}
//}

// ==============================

//public class SEL_18_Propertyfile {
//	public static void main(String[] args) throws IOException {
//		// create file output stream object for the properties file
//		FileOutputStream fis = new FileOutputStream(
//				"D:\\Study\\Java_Automation_git\\Selenium_Learning\\learning\\src\\main\\java\\selenium\\learning\\config-write.properties");
//		// create Properties class object to access properties file
//		Properties prop = new Properties();
//		// load the properties file
//		// set the properties
//		prop.setProperty("Selenium", "https://selenium.org");
//		prop.setProperty("Google", "https://google.com");
//		prop.setProperty("Yahoo", "https://yahoo.com");
//		// store the file into local system
//		prop.store(fis, "This is property file for test");
//		System.out.println("Execution completed");
//
//	}
//}
//==================

/* ============================================================
   PROGRAM 18: PROPERTY FILE HANDLING IN SELENIUM

   DEFINITION:

   A properties file stores configuration data separately
   from Java code.

   Examples:
   - URL
   - Username
   - Password
   - Browser
   - Environment
   - Timeout values

   BENEFIT:

   We can change configuration values without modifying
   the Java program.

   LOCATION USED:

   src/test/resources/config.properties

   Since the file is available in the classpath,
   we do not need to hardcode the complete file path.

   ============================================================ */

//public class SEL_18_PropertyFile {
//
//	public static void main(String[] args) throws IOException, InterruptedException {
//
//		// --------------------------------------------------------
//		// STEP 1: READ PROPERTY FILE FROM RESOURCES
//		// --------------------------------------------------------
//
//		InputStream inputStream = SEL_18_PropertyFile.class.getClassLoader().getResourceAsStream("config.properties");
//
//		// --------------------------------------------------------
//		// STEP 2: CHECK WHETHER FILE WAS FOUND
//		// --------------------------------------------------------
//
//		if (inputStream == null) {
//
//			System.out.println("config.properties file not found");
//
//			return;
//		}
//
//		// --------------------------------------------------------
//		// STEP 3: CREATE PROPERTIES OBJECT
//		// --------------------------------------------------------
//
//		Properties prop = new Properties();
//
//		// --------------------------------------------------------
//		// STEP 4: LOAD PROPERTY FILE
//		// --------------------------------------------------------
//
//		prop.load(inputStream);
//
//		// --------------------------------------------------------
//		// STEP 5: READ PROPERTY VALUES
//		// --------------------------------------------------------
//
//		String url = prop.getProperty("url");
//		String username = prop.getProperty("username");
//		String password = prop.getProperty("password");
//
//		System.out.println("URL      : " + url);
//		System.out.println("Username : " + username);
//
//		// --------------------------------------------------------
//		// STEP 6: LAUNCH BROWSER
//		// --------------------------------------------------------
//
//		WebDriver driver = new ChromeDriver();
//
//		driver.get(url);
//
//		Thread.sleep(2000);
//
//		// --------------------------------------------------------
//		// STEP 7: LOGIN USING PROPERTY FILE DATA
//		// --------------------------------------------------------
//
//		driver.findElement(By.id("username")).sendKeys(username);
//
//		driver.findElement(By.id("password")).sendKeys(password);
//
//		driver.findElement(By.id("submit")).click();
//
//		Thread.sleep(3000);
//
//		// --------------------------------------------------------
//		// STEP 8: PRINT CURRENT URL
//		// --------------------------------------------------------
//
//		System.out.println("URL after login: " + driver.getCurrentUrl());
//
//		// --------------------------------------------------------
//		// STEP 9: CLOSE RESOURCES
//		// --------------------------------------------------------
//
//		inputStream.close();
//
//		driver.quit();
//
//		System.out.println("Program execution completed");
//	}
//}

//=============================================

/* ============================================================
   PROGRAM 19: WRITING DATA INTO PROPERTY FILE

   DEFINITION:

   Properties class can also be used to write data
   into a .properties file.

   IMPORTANT METHODS:

   setProperty() -> Adds or updates a key-value pair.

   store()       -> Saves the Properties object into a file.

   EXAMPLE:

   browser=chrome
   environment=test
   timeout=20

   ============================================================ */

public class SEL_18_PropertyFile {

	public static void main(String[] args) throws IOException {

		// --------------------------------------------------------
		// STEP 1: CREATE PROPERTIES OBJECT
		// --------------------------------------------------------

		Properties prop = new Properties();

		// --------------------------------------------------------
		// STEP 2: ADD PROPERTY VALUES
		// --------------------------------------------------------

		prop.setProperty("browser", "chrome");
		prop.setProperty("environment", "test");
		prop.setProperty("timeout", "20");
		prop.setProperty("username", "student");

		// --------------------------------------------------------
		// STEP 3: CREATE OUTPUT STREAM
		// --------------------------------------------------------

		FileOutputStream fos = new FileOutputStream("src/test/resources/config-write.properties");

		// --------------------------------------------------------
		// STEP 4: WRITE DATA INTO PROPERTY FILE
		// --------------------------------------------------------

		prop.store(fos, "Selenium Automation Configuration");

		// --------------------------------------------------------
		// STEP 5: CLOSE FILE
		// --------------------------------------------------------

		fos.close();

		System.out.println("Properties written successfully.");
	}
}