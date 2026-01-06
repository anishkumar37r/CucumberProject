package hooks;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.AfterStep;
import cucumber.api.java.Before;
import cucumber.api.java.BeforeStep;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks extends DriverInstance{
	
	@Before
	public void setUp(Scenario scenario) {
		   
		WebDriverManager.chromedriver().clearDriverCache().setup();
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("http://demo.minute.fit/");
		
		System.out.println("Name" + scenario.getName());
		System.out.println("ID" + scenario.getId());
		System.out.println("URI" + scenario.getUri());
		System.out.println("Lines" + scenario.getLines());
		System.out.println("Tags" + scenario.getSourceTagNames());
		System.out.println("Status" + scenario.getStatus());
	}
	
	
	@After
	public void tearDown(Scenario scenario) {
		
		boolean failed = scenario.isFailed();
		System.out.println("is Failed" + failed);
		
		if(failed) {
			byte[] screenshotsAs = driver.getScreenshotAs(OutputType.BYTES);
			scenario.embed(screenshotsAs, "image/png");
		}
		   
		driver.quit();
		
	}
	
	
	@BeforeStep
	public void setUpStep(Scenario scenario) {
		
		boolean failed = scenario.isFailed();
		System.out.println("is Failed" + failed);
		
		if(failed) {
			byte[] screenshotsAs = driver.getScreenshotAs(OutputType.BYTES);
			scenario.embed(screenshotsAs, "image/png");
		}
		   
		driver.quit();
		
	}
	
	@AfterStep
	public void tearDownStep(Scenario scenario) {
		
		boolean failed = scenario.isFailed();
		System.out.println("is Failed" + failed);
		
		if(failed) {
			byte[] screenshotsAs = driver.getScreenshotAs(OutputType.BYTES);
			scenario.embed(screenshotsAs, "image/png");
		}
		   
		driver.quit();
		
	}

}
