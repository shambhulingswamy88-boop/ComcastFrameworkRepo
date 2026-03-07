package selenium_pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_page 
{
	@FindBy(id="name")
	private WebElement username;
	
	@FindBy(id="email")
	private WebElement email;
	
	@FindBy(id="password")
	private WebElement password;
	
	public  Home_page(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public void demo1(String str)
	{
		username.sendKeys(str);
	}
	public void demo2(String str1)
	{
		email.sendKeys(str1);
	}
	public void demo3(String str2)
	{
		password.sendKeys(str2);
	}

}
