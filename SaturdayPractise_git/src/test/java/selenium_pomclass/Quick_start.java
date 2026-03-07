package selenium_pomclass;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Quick_start
{
@FindBy(xpath ="//button[text()='Quick Start']")
private WebElement Quickbtn;

public Quick_start(WebDriver driver)
{
	PageFactory.initElements(driver,this);
}
  
public void demo()
{
	Quickbtn.click();
}
}
