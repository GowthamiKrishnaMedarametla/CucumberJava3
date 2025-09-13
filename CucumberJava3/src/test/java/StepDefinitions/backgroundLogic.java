package StepDefinitions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageFactory.homePageFactory;
import pageFactory.loginPageFactory;

public class backgroundLogic {
	
	WebDriver driver;
	homePageFactory home;
	loginPageFactory login;
	
	@Given("user launch the browser")
    public void user_launch_the_browser() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/v1/");
        System.out.println("Browser Launched Successfully");
    }

	@When("User provided {string} and {string} to login")
	public void valid_credentials_to_login(String username,String password)
	{
		login=new loginPageFactory(driver);
		login.enterUsername(username);
		login.enterPassword(password);
		login.clickLoginButton();
	}

	
	@Then("User navigated to homepage")
	public void verify_homepage_logo()
	{
		home=new homePageFactory(driver);
		home.isLogoDisplayed();
	}
	 
	@And("Click on hamburger icon")
	public void click_hamurger_logo()
	{
		home.clickOnHamburgerIcon();
	}
	
	@And("select All Items option")
	public void select_all_items()
	{
		home.clickOnAllItems();
	}
	
	@When("click on add to cart button")
	public void add_product_tocart()
	{
		home.clickOnAddToCart();
	}
	
	@Then("product should be added to cart")
	public void cart_withproducts()
	{
		home.isCartItemNumberDisplayed();
		
	}
	
	@And("Close the browser")
	public void close_browser() {
		driver.quit();
		}
	
//@Then("User should navigate to Item list page")
//	public void verify_itemlist_page()
//	{
//		home.isPageItemsDisplayed();
//	}
}
