package pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homePageFactory {
	
	WebDriver driver;
	@FindBy(id="shopping_cart_container")
	WebElement icon_cart;
	
	@FindBy(xpath="//div[@class='bm-burger-button']")
	WebElement icon_hamburger;
	
	@FindBy(id="inventory_sidebar_link")
	WebElement txt_allItems;
	
	@FindBy(xpath="//div[class='inventory_list']")
	WebElement page_items;
	
	@FindBy(xpath="(//button[contains(text(),'ADD TO CART')])[1]")
	WebElement btn_AddToCart;
	
	@FindBy(xpath="//div[@class='shopping_cart_container']//span")
	WebElement cart_items;
	
	@FindBy(css=".app_logo")
	WebElement logo_sauceDemo;
	
	public void clickOnHamburgerIcon()
	{
		icon_hamburger.click();
	}
	
	public void clickOnAllItems() 
	{
		txt_allItems.click();
	}
	
	public void isPageItemsDisplayed()
	{
		page_items.isDisplayed();
	}
	
	public void clickOnAddToCart()
	{
		btn_AddToCart.click();
	}
	
	public void isCartIconDisplayed()
	{
		icon_cart.isDisplayed();
	}
	
	public void isCartItemNumberDisplayed()
	{
		cart_items.isDisplayed();
	}
    
	public void isLogoDisplayed()
	{
		logo_sauceDemo.isDisplayed();
	}
	public homePageFactory(WebDriver driver)
    {
	 this.driver=driver;
	 PageFactory.initElements(driver, this);
	 
    }
}
