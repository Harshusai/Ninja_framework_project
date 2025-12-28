package baseTest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class baseclass_ninja {
	
	public WebDriver driver;
	
	@BeforeMethod
	public void setup() {

		 driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=product/product&path=57&product_id=49");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	
	@AfterMethod
	public void teardown() {
		driver.quit();
	}
}
