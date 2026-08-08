package javaautomation_03_testng;

//==================================
//Execution sequence
//Before Method
//Test case verifyPageTitle1
//After Method
//Before Method
//Test case verifyPageTitle2
//After Method
//==================================

//public class TNG_06_BeforeAfterMethod {
//	public WebDriver driver;
//
//	@BeforeMethod
//	public void beforeMethod() {
//		driver = new ChromeDriver();
//		System.out.println("Initialization of webdriver");
//	}
//
//	@Test
//	public void verifyPageTitle1() {
//		System.out.println("Execution started.......");
//		driver.get("https://www.gmail.com");
//		Assert.assertEquals("Gmail", driver.getTitle());
//	}
//
//	@Test
//	public void verifyPageTitle2() {
//		System.out.println("Execution started.......");
//		driver.get("http://www.yahoo.com/");
//		Assert.assertEquals("Yahoo", driver.getTitle());
//	}
//
//	@AfterMethod
//	public void afterMethod() {
//		System.out.println("closing of webdriver");
//		driver.quit();
//	}
//
//}
