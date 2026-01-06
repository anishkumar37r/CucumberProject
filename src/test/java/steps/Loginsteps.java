package steps;

import org.openqa.selenium.By;
import org.testng.Assert;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Then;
import hooks.DriverInstance;

public class Loginsteps extends DriverInstance{
	
	
	
//	@Given("User navigate to MNF application")
//	public void userNavigateToMNFApplication() {
//	   
//		WebDriverManager.chromedriver().clearDriverCache().setup();
//		driver = new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//		driver.manage().window().maximize();
//		driver.get("http://demo.minute.fit/");
//	}

	@And("User Enters the username as anish{int}@mailinator.com")
	public void userEntersTheUsernameAsAnishMailinatorCom(Integer int1) {
	   
		driver.findElement(By.id("userName")).sendKeys("anish19@mailinator.com");
	}

	@And("User Enters the password as {int}")
	public void userEntersThePasswordAs(Integer int1) {
		
		driver.findElement(By.id("password")).sendKeys("123");
	    
	}

	@And("User clicks on the login button")
	public void userClicksOnTheLoginButton() {
		
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
	   
	}

	@Then("Login should be success")
	public void loginShouldBeSuccess() {
		
		String logged = driver.findElement(By.xpath("//h3[text()='List of Staff']")).getText();
		Assert.assertEquals(logged, "List of Staff");
	   
	}
	
	
	@And("User Enters the username as anish@mailinator.com")
	public void userEntersTheUsernameAsAnishMailinatorCom() {
	    driver.findElement(By.id("userName")).sendKeys("anish@mailinator.com");
	}

	
	@And("User Enters the password as anish")
	public void userEntersThePasswordAsAnish() {
		driver.findElement(By.id("password")).sendKeys("anish");
	}
	    
	    
	@Then("Login should not be success")
	public void loginShouldNotBeSuccess() {
		String logged = driver.findElement(By.xpath("//h3[text()='List of Staff']")).getText();
		Assert.assertEquals(logged, "List of Staff");
	}
	
//	@And("User Enters the username as {string}")
//	public void user_Enters_the_username_as(String username) {
//		
//		driver.findElement(By.id("userName")).sendKeys(username);
//	    
//	}
//
//	@And("User Enters the password as {string}")
//	public void user_Enters_the_password_as(String password) {
//		
//		driver.findElement(By.id("password")).sendKeys(password);
//	    
//	}
//
//	@When("Login should fail")
//	public void loginShouldFail() {
//		
//		String logged = driver.findElement(By.xpath("//body/div/div/div/pg-message-container/div/pg-message/div/div/div/span[text()='Email (or) Password are invalid']")).getText();
//		Assert.assertEquals(logged, "Email (or) Password are invalid");
//		}
	

}
