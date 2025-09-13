package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class loginsteps {
    /*static WebDriver driver;

    @Given("User launch the browser")
    public void user_launch_the_browser() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/v1/");
        System.out.println("Browser Launched Successfully");
    }

    //@When("User provided valid user name and password")
    @When("User provided valid {string} and {string}")
    public void user_credentials(String username, String password) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        System.out.println("Provided both user name and password to login");
    }

    @And("User clicked on Login button")
    public void click_on_login() {
        driver.findElement(By.id("login-button")).click();
        System.out.println("Clicked on login button");
    }

    @Then("User is navigated to Homepage")
    public void user_navigatedto_homepage() {
        Assert.assertTrue(
            driver.findElements(By.xpath("//div[@class='app_logo']")).size() > 0,"User is on HomePage" );
            System.out.println("Sauce Demo Logo visible");
       
    }

    @And("Close the browser")
    public void close_browser() {
        driver.quit();
        System.out.println("Browser closed successfully");
    }
*/
}