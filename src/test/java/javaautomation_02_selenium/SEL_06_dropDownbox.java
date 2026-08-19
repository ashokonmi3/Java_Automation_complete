package javaautomation_02_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/*
 * Select is a class which is provided by Selenium to perform multiple
 * operations on DropDown object and Multiple Select object. This class can be
 * found under the Selenium�s Support.UI.Select package. As Select is also an
 * ordinary class, so it�s object is also created by a New keyword with regular
 * class creation syntax. It clearly says that Select is asking for a element
 * type object for its constructor. The code will be:
 */
//
//public class SEL_06_dropDownbox {
//
//	public static void main(String[] args) throws InterruptedException {
//		WebDriver driver = new ChromeDriver();
//		String baseURL = "https://ashokonmi3.github.io/Selenium.Pages/SEL_01_WebDriverDemoWebsite.html";
//		driver.get(baseURL);
//		Thread.sleep(3000);
//		Select drpSubject = new Select(driver.findElement(By.name("languages")));
//		drpSubject.selectByIndex(5);// index starts with 0
//		Thread.sleep(5000);
//		drpSubject.selectByVisibleText("JavaScript");
//		Thread.sleep(3000);
//		drpSubject.selectByValue("Python");
//		Thread.sleep(3000);
//		driver.quit();
//	}
//}

// ======================================================
// ===================================
// // Selecting Items in a Multiple SELECT elements
// -------------------------
//public class SEL_06_dropDownbox {
//	public static void main(String[] args) throws InterruptedException {
//		WebDriver driver = new ChromeDriver();
//		driver.get("http://jsbin.com/osebed/2");
//		Select fruits = new Select(driver.findElement(By.id("fruits")));
//		fruits.selectByValue("banana");
//		Thread.sleep(2000);
//		fruits.selectByValue("orange");
//		Thread.sleep(2000);
//		fruits.selectByIndex(3);
//		Thread.sleep(2000);
//		System.out.println(" i am after first select");
//		fruits.deselectByValue("orange");
//		Thread.sleep(2000);
//		fruits.deselectAll();
//		Thread.sleep(2000);
//		// fruits.selectAll(); Not supported
//		driver.quit();
//	}
//}
//// =====================================================
// Assignment :
// Write a program to select all elements of dropdown

//===========================================

/* ============================================================
   SELENIUM DROPDOWN HANDLING

   DEFINITION:
   A DropDown is a web element that allows the user to select
   one or more options from a list.

   In HTML, a traditional dropdown is normally created using
   the <select> tag and <option> tags.

   Example:

   <select name="languages">
       <option value="Java">Java</option>
       <option value="Python">Python</option>
       <option value="JavaScript">JavaScript</option>
   </select>


   SELENIUM SELECT CLASS:

   Selenium provides the Select class specifically for handling
   HTML <select> dropdown elements.

   Package:

   org.openqa.selenium.support.ui.Select


   IMPORTANT:

   Select class works ONLY when the HTML element uses:

   <select>

   It will NOT work directly with custom dropdowns created using:

   <div>
   <span>
   <ul>
   <li>


   CREATING SELECT OBJECT:

   First locate the <select> element:

   WebElement element = driver.findElement(By.name("languages"));

   Then pass that WebElement to the Select constructor:

   Select dropdown = new Select(element);


   COMMON SELECT METHODS:

   selectByIndex()
   selectByVisibleText()
   selectByValue()

   MULTIPLE SELECT METHODS:

   deselectByIndex()
   deselectByValue()
   deselectByVisibleText()
   deselectAll()

   OTHER USEFUL METHODS:

   getOptions()
   getFirstSelectedOption()
   getAllSelectedOptions()
   isMultiple()

 ============================================================ */

/* ============================================================
   PROGRAM 1: SELECT DROPDOWN OPTION USING INDEX

   DEFINITION:

   selectByIndex() selects an option based on its position
   inside the dropdown.

   Index starts from 0.

   First option  = index 0
   Second option = index 1
   Third option  = index 2

   SYNTAX:

   dropdown.selectByIndex(indexNumber);

 ============================================================ */

//public class SEL_06_dropDownbox {
//
//	public static void main(String[] args) throws InterruptedException {
//
//		System.out.println("==========================================");
//		System.out.println("PROGRAM 1: SELECT DROPDOWN USING INDEX");
//		System.out.println("==========================================");
//
//		System.out.println("Launching Chrome browser...");
//
//		WebDriver driver = new ChromeDriver();
//
//		String baseURL = "https://ashokonmi3.github.io/Selenium.Pages/SEL_01_WebDriverDemoWebsite.html";
//
//		System.out.println("Opening application...");
//		System.out.println("URL: " + baseURL);
//
//		driver.get(baseURL);
//
//		Thread.sleep(3000);
//
//		System.out.println("Locating Languages dropdown...");
//
//		WebElement languageElement = driver.findElement(By.name("languages"));
//
//		System.out.println("Creating Select class object...");
//
//		Select languageDropdown = new Select(languageElement);
//
//		System.out.println("Selecting option available at index 5...");
//
//		languageDropdown.selectByIndex(5);
//
//		System.out.println("Option selected successfully using index.");
//
//		Thread.sleep(3000);
//
//		System.out.println("Closing browser...");
//
//		driver.quit();
//
//		System.out.println("PROGRAM 1 COMPLETED");
//	}
//}

/*
 * ============================================================ PROGRAM 2:
 * SELECT DROPDOWN OPTION USING VISIBLE TEXT
 * 
 * DEFINITION:
 * 
 * selectByVisibleText() selects an option using the text displayed to the user
 * inside the dropdown.
 * 
 * Example HTML:
 * 
 * <option value="javascript">JavaScript</option>
 * 
 * Visible Text = JavaScript
 * 
 * SYNTAX:
 * 
 * dropdown.selectByVisibleText("JavaScript");
 * 
 * NOTE:
 * 
 * The text should normally match the visible option text.
 * 
 * ============================================================
 */

*

public class SEL_06_dropDownbox {
	**
	public static void main(String[] args) throws InterruptedException {
 * 
 * System.out.println("==============================================");
 * System.out.println("PROGRAM 2: SELECT USING VISIBLE TEXT");
 * System.out.println("==============================================");
 * 
 * WebDriver driver = new ChromeDriver();
 * 
 * String baseURL =
 * "https://ashokonmi3.github.io/Selenium.Pages/SEL_01_WebDriverDemoWebsite.html";
 * 
 * System.out.println("Opening application...");
 * 
 * driver.get(baseURL);
 * 
 * Thread.sleep(3000);
 * 
 * WebElement languageElement = driver.findElement(By.name("languages"));
 * 
 * Select languageDropdown = new Select(languageElement);
 * 
 * System.out.println("Selecting JavaScript using visible text...");
 * 
 * languageDropdown.selectByVisibleText("JavaScript");
 * 
 * System.out.println("JavaScript selected successfully.");
 * 
 * Thread.sleep(3000);
 * 
 * driver.quit();
 * 
 * System.out.println("Browser closed.");
 * System.out.println("PROGRAM 2 COMPLETED"); }
}

/*
 * ============================================================ PROGRAM 3:
 * SELECT DROPDOWN OPTION USING VALUE
 * 
 * DEFINITION:
 * 
 * selectByValue() selects an option based on the value specified inside the
 * HTML value attribute.
 * 
 * Example:
 * 
 * <option value="Python">Python Programming</option>
 * 
 * Here:
 * 
 * Visible Text = Python Programming Value = Python
 * 
 * SYNTAX:
 * 
 * dropdown.selectByValue("Python");
 * 
 * ============================================================
 */

/*
 * public class SEL_06_dropDownbox {
 * 
 * public static void main(String[] args) throws InterruptedException {
 * 
 * System.out.println("========================================");
 * System.out.println("PROGRAM 3: SELECT USING VALUE");
 * System.out.println("========================================");
 * 
 * WebDriver driver = new ChromeDriver();
 * 
 * driver.get(
 * "https://ashokonmi3.github.io/Selenium.Pages/SEL_01_WebDriverDemoWebsite.html"
 * );
 * 
 * Thread.sleep(3000);
 * 
 * Select languageDropdown = new
 * Select(driver.findElement(By.name("languages")));
 * 
 * System.out.println("Selecting dropdown option using value = Python");
 * 
 * languageDropdown.selectByValue("Python");
 * 
 * System.out.println("Python selected successfully.");
 * 
 * Thread.sleep(3000);
 * 
 * driver.quit();
 * 
 * System.out.println("PROGRAM 3 COMPLETED"); } }
 */

/*
 * ============================================================ PROGRAM 4:
 * DIFFERENT WAYS OF SELECTING DROPDOWN OPTIONS
 * 
 * DEFINITION:
 * 
 * Selenium provides three commonly used methods for selecting an option from a
 * standard dropdown.
 * 
 * 1. selectByIndex() 2. selectByVisibleText() 3. selectByValue()
 * 
 * This program demonstrates all three methods one by one.
 * 
 * ============================================================
 */

/*
 * public class SEL_06_dropDownbox {
 * 
 * public static void main(String[] args) throws InterruptedException {
 * 
 * System.out.println("==============================================");
 * System.out.println("PROGRAM 4: THREE DROPDOWN SELECTION METHODS");
 * System.out.println("==============================================");
 * 
 * WebDriver driver = new ChromeDriver();
 * 
 * String baseURL =
 * "https://ashokonmi3.github.io/Selenium.Pages/SEL_01_WebDriverDemoWebsite.html";
 * 
 * driver.get(baseURL);
 * 
 * Thread.sleep(3000);
 * 
 * Select languageDropdown = new
 * Select(driver.findElement(By.name("languages")));
 * 
 * // ---------------------------------------------------- // METHOD 1:
 * selectByIndex() // ----------------------------------------------------
 * 
 * System.out.println("STEP 1: Selecting option using index...");
 * 
 * languageDropdown.selectByIndex(5);
 * 
 * System.out.println("Selection using index completed.");
 * 
 * Thread.sleep(3000);
 * 
 * 
 * // ---------------------------------------------------- // METHOD 2:
 * selectByVisibleText() // ----------------------------------------------------
 * 
 * System.out.println("STEP 2: Selecting JavaScript using visible text...");
 * 
 * languageDropdown.selectByVisibleText("JavaScript");
 * 
 * System.out.println("JavaScript selected.");
 * 
 * Thread.sleep(3000);
 * 
 * 
 * // ---------------------------------------------------- // METHOD 3:
 * selectByValue() // ----------------------------------------------------
 * 
 * System.out.println("STEP 3: Selecting Python using value...");
 * 
 * languageDropdown.selectByValue("Python");
 * 
 * System.out.println("Python selected.");
 * 
 * Thread.sleep(3000);
 * 
 * 
 * System.out.println("Closing browser...");
 * 
 * driver.quit();
 * 
 * System.out.println("PROGRAM 4 COMPLETED"); } }
 */

/*
 * ============================================================ PROGRAM 5: GET
 * ALL OPTIONS FROM DROPDOWN
 * 
 * DEFINITION:
 * 
 * getOptions() returns all options available inside a dropdown.
 * 
 * RETURN TYPE:
 * 
 * List<WebElement>
 * 
 * SYNTAX:
 * 
 * List<WebElement> options = dropdown.getOptions();
 * 
 * We can then use a loop to print each option.
 * 
 * ============================================================
 */

/*
 * public class SEL_06_dropDownbox {
 * 
 * public static void main(String[] args) throws InterruptedException {
 * 
 * System.out.println("===========================================");
 * System.out.println("PROGRAM 5: GET ALL DROPDOWN OPTIONS");
 * System.out.println("===========================================");
 * 
 * WebDriver driver = new ChromeDriver();
 * 
 * driver.get(
 * "https://ashokonmi3.github.io/Selenium.Pages/SEL_01_WebDriverDemoWebsite.html"
 * );
 * 
 * Thread.sleep(3000);
 * 
 * Select languageDropdown = new
 * Select(driver.findElement(By.name("languages")));
 * 
 * System.out.println("Getting all options from dropdown...");
 * 
 * List<WebElement> allOptions = languageDropdown.getOptions();
 * 
 * System.out.println("Total number of options: " + allOptions.size());
 * 
 * System.out.println("----------------------------------");
 * System.out.println("OPTIONS AVAILABLE:");
 * System.out.println("----------------------------------");
 * 
 * for (WebElement option : allOptions) {
 * 
 * System.out.println(option.getText()); }
 * 
 * driver.quit();
 * 
 * System.out.println("PROGRAM 5 COMPLETED"); } }
 */

/*
 * ============================================================ PROGRAM 6: GET
 * CURRENTLY SELECTED OPTION
 * 
 * DEFINITION:
 * 
 * getFirstSelectedOption() returns the currently selected option from the
 * dropdown.
 * 
 * This method is commonly used to validate whether Selenium selected the
 * expected option.
 * 
 * SYNTAX:
 * 
 * dropdown.getFirstSelectedOption();
 * 
 * ============================================================
 */

/*
 * public class SEL_06_dropDownbox {
 * 
 * public static void main(String[] args) throws InterruptedException {
 * 
 * System.out.println("============================================");
 * System.out.println("PROGRAM 6: GET SELECTED DROPDOWN OPTION");
 * System.out.println("============================================");
 * 
 * WebDriver driver = new ChromeDriver();
 * 
 * driver.get(
 * "https://ashokonmi3.github.io/Selenium.Pages/SEL_01_WebDriverDemoWebsite.html"
 * );
 * 
 * Thread.sleep(3000);
 * 
 * Select languageDropdown = new
 * Select(driver.findElement(By.name("languages")));
 * 
 * System.out.println("Selecting JavaScript...");
 * 
 * languageDropdown.selectByVisibleText("JavaScript");
 * 
 * WebElement selectedOption = languageDropdown.getFirstSelectedOption();
 * 
 * System.out.println( "Currently selected option: " + selectedOption.getText()
 * );
 * 
 * Thread.sleep(2000);
 * 
 * driver.quit();
 * 
 * System.out.println("PROGRAM 6 COMPLETED"); } }
 */

/*
 * ============================================================ PROGRAM 7: CHECK
 * WHETHER DROPDOWN SUPPORTS MULTIPLE SELECTION
 * 
 * DEFINITION:
 * 
 * Some HTML <select> elements allow only one selection.
 * 
 * Example:
 * 
 * <select>
 * 
 * Some dropdowns allow multiple selections:
 * 
 * <select multiple>
 * 
 * Selenium provides isMultiple() to identify whether the dropdown supports
 * multiple selection.
 * 
 * RETURN TYPE:
 * 
 * boolean
 * 
 * ============================================================
 */

/*
 * public class SEL_06_dropDownbox {
 * 
 * public static void main(String[] args) throws InterruptedException {
 * 
 * System.out.println("=============================================");
 * System.out.println("PROGRAM 7: CHECK MULTIPLE SELECT SUPPORT");
 * System.out.println("=============================================");
 * 
 * WebDriver driver = new ChromeDriver();
 * 
 * driver.get("http://jsbin.com/osebed/2");
 * 
 * Thread.sleep(3000);
 * 
 * Select fruits = new Select(driver.findElement(By.id("fruits")));
 * 
 * boolean multipleSelection = fruits.isMultiple();
 * 
 * System.out.println( "Does this dropdown support multiple selection? " +
 * multipleSelection );
 * 
 * driver.quit();
 * 
 * System.out.println("PROGRAM 7 COMPLETED"); } }
 */

/*
 * ============================================================ PROGRAM 8:
 * MULTIPLE SELECT DROPDOWN
 * 
 * DEFINITION:
 * 
 * A multiple-select dropdown allows more than one option to remain selected at
 * the same time.
 * 
 * HTML example:
 * 
 * <select multiple>
 * 
 * Selenium Select class can select multiple options if the dropdown supports
 * multiple selection.
 * 
 * ============================================================
 */

/*
 * public class SEL_06_dropDownbox {
 * 
 * public static void main(String[] args) throws InterruptedException {
 * 
 * System.out.println("========================================");
 * System.out.println("PROGRAM 8: MULTIPLE SELECT DROPDOWN");
 * System.out.println("========================================");
 * 
 * WebDriver driver = new ChromeDriver();
 * 
 * System.out.println("Opening multiple-select dropdown page...");
 * 
 * driver.get("http://jsbin.com/osebed/2");
 * 
 * Thread.sleep(3000);
 * 
 * Select fruits = new Select(driver.findElement(By.id("fruits")));
 * 
 * System.out.println( "Multiple selection supported: " + fruits.isMultiple() );
 * 
 * 
 * // ---------------------------------------------------- // SELECT BANANA
 * USING VALUE // ----------------------------------------------------
 * 
 * System.out.println("Selecting Banana...");
 * 
 * fruits.selectByValue("banana");
 * 
 * System.out.println("Banana selected.");
 * 
 * Thread.sleep(2000);
 * 
 * 
 * // ---------------------------------------------------- // SELECT ORANGE
 * USING VALUE // ----------------------------------------------------
 * 
 * System.out.println("Selecting Orange...");
 * 
 * fruits.selectByValue("orange");
 * 
 * System.out.println("Orange selected.");
 * 
 * Thread.sleep(2000);
 * 
 * 
 * // ---------------------------------------------------- // SELECT ANOTHER
 * OPTION USING INDEX // ----------------------------------------------------
 * 
 * System.out.println("Selecting option at index 3...");
 * 
 * fruits.selectByIndex(3);
 * 
 * System.out.println("Option at index 3 selected.");
 * 
 * Thread.sleep(2000);
 * 
 * 
 * System.out.println( "Multiple fruits are currently selected." );
 * 
 * 
 * // ---------------------------------------------------- // DESELECT ORANGE //
 * ----------------------------------------------------
 * 
 * System.out.println("Deselecting Orange...");
 * 
 * fruits.deselectByValue("orange");
 * 
 * System.out.println("Orange deselected.");
 * 
 * Thread.sleep(2000);
 * 
 * 
 * // ---------------------------------------------------- // DESELECT
 * EVERYTHING // ----------------------------------------------------
 * 
 * System.out.println("Deselecting all selected fruits...");
 * 
 * fruits.deselectAll();
 * 
 * System.out.println("All selections cleared.");
 * 
 * Thread.sleep(2000);
 * 
 * driver.quit();
 * 
 * System.out.println("PROGRAM 8 COMPLETED"); } }
 */

/*
 * ============================================================ PROGRAM 9: GET
 * ALL SELECTED OPTIONS FROM MULTIPLE DROPDOWN
 * 
 * DEFINITION:
 * 
 * getAllSelectedOptions() returns all currently selected options from a
 * multiple-select dropdown.
 * 
 * RETURN TYPE:
 * 
 * List<WebElement>
 * 
 * ============================================================
 */

/*
 * public class SEL_06_dropDownbox {
 * 
 * public static void main(String[] args) throws InterruptedException {
 * 
 * System.out.println("===============================================");
 * System.out.println("PROGRAM 9: GET ALL SELECTED OPTIONS");
 * System.out.println("===============================================");
 * 
 * WebDriver driver = new ChromeDriver();
 * 
 * driver.get("http://jsbin.com/osebed/2");
 * 
 * Thread.sleep(3000);
 * 
 * Select fruits = new Select(driver.findElement(By.id("fruits")));
 * 
 * System.out.println("Selecting multiple fruits...");
 * 
 * fruits.selectByValue("banana"); fruits.selectByValue("orange");
 * fruits.selectByIndex(3);
 * 
 * System.out.println("Selections completed.");
 * 
 * List<WebElement> selectedFruits = fruits.getAllSelectedOptions();
 * 
 * System.out.println( "Number of selected options: " + selectedFruits.size() );
 * 
 * System.out.println("--------------------------------");
 * System.out.println("SELECTED FRUITS:");
 * System.out.println("--------------------------------");
 * 
 * for (WebElement fruit : selectedFruits) {
 * 
 * System.out.println(fruit.getText()); }
 * 
 * Thread.sleep(2000);
 * 
 * driver.quit();
 * 
 * System.out.println("PROGRAM 9 COMPLETED"); } }
 */

/*
 * ============================================================ PROGRAM 10:
 * SELECT ALL OPTIONS FROM MULTIPLE SELECT DROPDOWN
 * 
 * IMPORTANT:
 * 
 * Selenium Select class does NOT provide:
 * 
 * selectAll()
 * 
 * There is no method such as:
 * 
 * fruits.selectAll();
 * 
 * To select all options, we:
 * 
 * 1. Get all available options using getOptions() 2. Loop through every
 * WebElement 3. Call click() on every option
 * 
 * OR
 * 
 * Use selectByIndex() inside a loop.
 * 
 * ============================================================
 */

/*
 * public class SEL_06_dropDownbox {
 * 
 * public static void main(String[] args) throws InterruptedException {
 * 
 * System.out.println("===========================================");
 * System.out.println("PROGRAM 10: SELECT ALL DROPDOWN OPTIONS");
 * System.out.println("===========================================");
 * 
 * WebDriver driver = new ChromeDriver();
 * 
 * driver.get("http://jsbin.com/osebed/2");
 * 
 * Thread.sleep(3000);
 * 
 * Select fruits = new Select(driver.findElement(By.id("fruits")));
 * 
 * if (fruits.isMultiple()) {
 * 
 * System.out.println( "Dropdown supports multiple selection." );
 * 
 * List<WebElement> allOptions = fruits.getOptions();
 * 
 * System.out.println( "Total available options: " + allOptions.size() );
 * 
 * System.out.println( "Selecting all available options..." );
 * 
 * for (int i = 0; i < allOptions.size(); i++) {
 * 
 * fruits.selectByIndex(i);
 * 
 * System.out.println( "Selected: " + allOptions.get(i).getText() ); }
 * 
 * System.out.println( "All dropdown options selected successfully." );
 * 
 * } else {
 * 
 * System.out.println( "This dropdown does not support multiple selection." ); }
 * 
 * Thread.sleep(3000);
 * 
 * driver.quit();
 * 
 * System.out.println("PROGRAM 10 COMPLETED"); } }
 */

/*
 * ============================================================ PROGRAM 11:
 * COMPLETE MULTIPLE SELECT DEMONSTRATION
 * 
 * THIS PROGRAM DEMONSTRATES:
 * 
 * 1. Opening the application 2. Creating Select object 3. Checking isMultiple()
 * 4. Selecting multiple values 5. Printing selected values 6. Deselecting one
 * value 7. Printing remaining selected values 8. Deselecting all values
 * 
 * ============================================================
 */

/*
 * public class SEL_06_dropDownbox {
 * 
 * public static void main(String[] args) throws InterruptedException {
 * 
 * System.out.println("==============================================");
 * System.out.println("PROGRAM 11: COMPLETE MULTIPLE SELECT DEMO");
 * System.out.println("==============================================");
 * 
 * WebDriver driver = new ChromeDriver();
 * 
 * System.out.println("Opening application...");
 * 
 * driver.get("http://jsbin.com/osebed/2");
 * 
 * Thread.sleep(3000);
 * 
 * Select fruits = new Select(driver.findElement(By.id("fruits")));
 * 
 * System.out.println( "Multiple select supported: " + fruits.isMultiple() );
 * 
 * 
 * // ---------------------------------------------------- // SELECT MULTIPLE
 * OPTIONS // ----------------------------------------------------
 * 
 * System.out.println("\nSelecting Banana..."); fruits.selectByValue("banana");
 * 
 * System.out.println("Selecting Orange..."); fruits.selectByValue("orange");
 * 
 * System.out.println("Selecting option at index 3...");
 * fruits.selectByIndex(3);
 * 
 * 
 * // ---------------------------------------------------- // PRINT SELECTED
 * OPTIONS // ----------------------------------------------------
 * 
 * System.out.println("\nSelected fruits are:");
 * 
 * List<WebElement> selectedOptions = fruits.getAllSelectedOptions();
 * 
 * for (WebElement option : selectedOptions) {
 * 
 * System.out.println(option.getText()); }
 * 
 * 
 * // ---------------------------------------------------- // DESELECT ONE
 * OPTION // ----------------------------------------------------
 * 
 * Thread.sleep(2000);
 * 
 * System.out.println("\nDeselecting Orange...");
 * 
 * fruits.deselectByValue("orange");
 * 
 * 
 * // ---------------------------------------------------- // PRINT REMAINING
 * SELECTIONS // ----------------------------------------------------
 * 
 * System.out.println("\nRemaining selected fruits:");
 * 
 * selectedOptions = fruits.getAllSelectedOptions();
 * 
 * for (WebElement option : selectedOptions) {
 * 
 * System.out.println(option.getText()); }
 * 
 * 
 * // ---------------------------------------------------- // DESELECT
 * EVERYTHING // ----------------------------------------------------
 * 
 * Thread.sleep(2000);
 * 
 * System.out.println("\nDeselecting all options...");
 * 
 * fruits.deselectAll();
 * 
 * System.out.println("All options have been deselected.");
 * 
 * Thread.sleep(2000);
 * 
 * driver.quit();
 * 
 * System.out.println("\nBrowser closed.");
 * System.out.println("PROGRAM 11 COMPLETED"); } }
 */

/*
 * ============================================================ IMPORTANT NOTES
 * FOR SELENIUM DROPDOWNS
 * 
 * 1. Select class works only with HTML <select> elements.
 * 
 * 2. Create Select object using:
 * 
 * Select dropdown = new Select(driver.findElement(By.locator()));
 * 
 * 3. Three selection methods:
 * 
 * selectByIndex() selectByVisibleText() selectByValue()
 * 
 * 4. Index starts from 0.
 * 
 * 5. Multiple-select dropdown can be checked using:
 * 
 * isMultiple()
 * 
 * 6. Deselect methods work only with multiple-select dropdowns:
 * 
 * deselectByIndex() deselectByValue() deselectByVisibleText() deselectAll()
 * 
 * 7. To get all dropdown options:
 * 
 * getOptions()
 * 
 * 8. To get currently selected option:
 * 
 * getFirstSelectedOption()
 * 
 * 9. To get all selected options:
 * 
 * getAllSelectedOptions()
 * 
 * 10. Selenium does NOT provide selectAll().
 * 
 * 11. For modern/custom dropdowns built using DIV, LI or SPAN, use normal
 * Selenium WebElement operations such as:
 * 
 * click() findElement() findElements()
 * 
 * ============================================================
 */

/*
 * ============================================================ ASSIGNMENT 1
 * 
 * Write a Selenium program to:
 * 
 * 1. Open a page containing a dropdown. 2. Locate the dropdown. 3. Create a
 * Select object. 4. Print all available options. 5. Select one option using
 * index. 6. Select another option using visible text. 7. Select another option
 * using value. 8. Print the currently selected option.
 * 
 * ============================================================
 */

/*
 * ============================================================ ASSIGNMENT 2
 * 
 * Write a Selenium program for a multiple-select dropdown.
 * 
 * Requirements:
 * 
 * 1. Check whether the dropdown supports multiple selection. 2. Print all
 * available options. 3. Select every option. 4. Print all selected options. 5.
 * Deselect one option. 6. Print remaining selected options. 7. Deselect all
 * options.
 * 
 * ============================================================
 */
