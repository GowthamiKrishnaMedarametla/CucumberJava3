//package StepDefinitions;
//
//import java.time.Duration;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import pageFactory.homePageFactory;
//import pageFactory.loginPageFactory;
//
//public class PageFactoryLogin {
//
//	WebDriver driver;
//    loginPageFactory login;
//    homePageFactory home;
//    @Given("User launch the browser")
//    public void user_launch_the_browser() {
//        driver = new ChromeDriver();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//        driver.manage().window().maximize();
//        driver.get("https://www.saucedemo.com/v1/");
//        System.out.println("Browser Launched Successfully");
//    }
//
//    //@When("User provided valid user name and password")
//    @When("User provided valid {string} and {string}")
//    public void user_credentials(String username, String password) {
//       login=new loginPageFactory(driver);
//       login.enterUsername(username);
//       login.enterPassword(password);
//       
//     System.out.println("Provided both user name and password to login");
//    }
//
//    @And("User clicked on Login button")
//    public void click_on_login() {
//    	login.clickLoginButton();
//       System.out.println("Clicked on login button");
//    }
//
//    @Then("User is navigated to Homepage")
//    public void user_navigatedto_homepage() {
//    	home=new homePageFactory(driver);
//    	home.isCartIconDisplayed();
//        }
//
//    @And("Close the browser")
//    public void close_browser() {
//        driver.quit();
//        System.out.println("Browser closed successfully");
//}}
