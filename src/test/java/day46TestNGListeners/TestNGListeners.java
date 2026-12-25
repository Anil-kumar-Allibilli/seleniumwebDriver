package day46TestNGListeners;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(day46TestNGListeners.MyListenerClass.class)
public class TestNGListeners 
{
	//when we want to perform any action after the test execution is completed pass/fail/skip then that action is called post actions, to perform this post actions we are using a concept called Listeners in TestNG, Listener class(it contains method which should implements by ItestListner interface)
	
	// 1) Create Test class
	// 2) Create Listener class (it should be implemented from ItestListener interface)
	// 3) create XML file and include both test case and listeners class
	
	//for in XML we will have only 1 listener for multiple classes because post actions should be same for test case methods
	WebDriver driver;
	
	@BeforeClass
	void setUp() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
	
	@Test(priority=1)
	void testLogo()
	{
		boolean logo = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		Assert.assertEquals(logo, true);
	}
	
	@Test(priority=2)
	void testAppURL()
	{
		Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.,orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test(priority=3, dependsOnMethods = {"testAppURL"})
	void testgetHomePageTitle()
	{
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	}
	
	@AfterClass
	void tearDown()
	{
		driver.quit();
	}
}
