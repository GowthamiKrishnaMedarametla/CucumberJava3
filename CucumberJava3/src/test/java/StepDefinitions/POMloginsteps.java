//package StepDefinitions;
//
//
//	
//
//	import io.cucumber.java.en.Given;
//	import io.cucumber.java.en.Then;
//	import io.cucumber.java.en.When;
//	import io.cucumber.java.en.And;
//
//	import java.time.Duration;
//
//	import org.openqa.selenium.WebDriver;
//	import org.openqa.selenium.chrome.ChromeDriver;
//	import PageObjects.loginPage;
//	
//	
//
//	public class POMloginsteps {
//	    WebDriver driver;
//	    loginPage login;
//	    @Given("User launch the browser")
//	    public void user_launch_the_browser() {
//	        driver = new ChromeDriver();
//	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//	        driver.manage().window().maximize();
//	        driver.get("https://www.saucedemo.com/v1/");
//	        System.out.println("Browser Launched Successfully");
//	    }
//
//	    //@When("User provided valid user name and password")
//	    @When("User provided valid {string} and {string}")
//	    public void user_credentials(String username, String password) {
//	       login=new loginPage(driver);
//	       login.enterUsername(username);
//	       login.enterPassword(password);
//	       
//	     System.out.println("Provided both user name and password to login");
//	    }
//
//	    @And("User clicked on Login button")
//	    public void click_on_login() {
//	    	login.clickLoginButton();
//	       System.out.println("Clicked on login button");
//	    }
//
//	    @Then("User is navigated to Homepage")
//	    public void user_navigatedto_homepage() {
//	    	login.isAppLogoDisplayed();
//	        }
//
//	    @And("Close the browser")
//	    public void close_browser() {
//	        driver.quit();
//	        System.out.println("Browser closed successfully");
//	    }
//	}
//
// 
