package Interviews_practise;

import static org.testng.Assert.assertEquals;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.internal.invokers.AbstractParallelWorker.Arguments;

public class Hide_show_element 
{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);
		WebElement show = driver.findElement(By.xpath("//input[@id='show-textbox']"));
	   if(show.isDisplayed())
	   {
		   show.click();
		   System.out.println("text field is displaying");
	   }
	   else
		   System.out.println("text field is not displaying ");
	}


@Test
public void open() throws InterruptedException
{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Thread.sleep(3000);
WebElement button = driver.findElement(By.xpath("//input[@id='checkBoxOption1']"));
	//.click();
    if(button.isEnabled())
    {
    	button.click();
    	System.out.println("Button is enabled");
    }
    else
    	System.out.println("button is not enabled");
}
@Test
public void popup() throws InterruptedException
{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Thread.sleep(3000);
	driver.findElement(By.xpath("//input[@id='alertbtn']")).click();
	Alert alt = driver.switchTo().alert();
	alt.accept();	
}
@Test
public void switchwindow() throws InterruptedException
{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Thread.sleep(3000);
	driver.findElement(By.xpath("//button[text()='Open Window']")).click();
    String parent = driver.getWindowHandle();
    Set<String> child = driver.getWindowHandles();
    for(String all:child)
    {
    	driver.switchTo().window(all);
    	@Nullable
		String url = driver.getCurrentUrl();
    	System.out.println(url);
    }
   }

@Test
public void Irctc() throws InterruptedException, AWTException
{
	ChromeOptions opt=new ChromeOptions();
	opt.addArguments("--disable-notifications");
	WebDriver driver=new ChromeDriver(opt);
	driver.manage().window().maximize();
	driver.get("https://www.irctc.co.in/nget/train-search");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Thread.sleep(3000);
	driver.findElement(By.xpath("(//input[@role='searchbox'])[1]")).sendKeys("");
   driver.findElement(By.xpath("(//button[@type='submit'])[1]")).click();
	driver.findElement(By.xpath("(//input[@aria-haspopup='true'])[1]")).sendKeys("Bidar");
	driver.findElement(By.xpath("(//input[@aria-haspopup='true'])[2]")).sendKeys("KSR BENGALURU - SBC ");
   Thread.sleep(3000);
   WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']")));
	//WebElement element = driver.findElement(By.xpath("//button[@type='submit']"));
	Thread.sleep(2000);
    element.click();
	//element.sendKeys(Keys.ENTER);
	// Thread.sleep(3000);
//	 Robot r=new Robot();
//	 r.keyPress(KeyEvent.VK_ENTER);
//	 r.keyRelease(KeyEvent.VK_ENTER);
//	JavascriptExecutor jse=(JavascriptExecutor)driver;
//	 jse.executeScript("arguments[0].click();", element);
//	 jse.executeScript("arguments[0].click();",element);
}
@Test
public void Tomatoprice() throws InterruptedException
{
	 String productname="//h4[text()='Mushroom - 1 Kg']";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Thread.sleep(3000);
	String pname = driver.findElement(By.xpath(productname)).getText();
	System.out.println("pname"+pname);
	
	WebElement price=driver.findElement(By.xpath(productname+"/preceding-sibling::div/following-sibling::p"));
    System.out.println("price"+price.getText());
    
   String Totalvalue= price.getText(); 
   int num=new Integer(Totalvalue);
   int actvalue=num*3;
   //System.out.println(actvalue);
    WebElement cart = driver.findElement(By.xpath(productname+"/preceding-sibling::div/following-sibling::p/following-sibling::div/child::a[@class='increment']"));
    //WebElement cart = driver.findElement(By.xpath("//h4[text()='Tomato - 1 Kg']/preceding-sibling::div/following-sibling::p/following-sibling::div/child::a[@class='increment']"));
    cart.click();
    cart.click();
    
    driver.findElement(By.xpath(productname+"/preceding-sibling::div/following-sibling::p/following-sibling::div/child::a[@class='increment']/parent::div/following-sibling::div[@class='product-action']/child::button")).click();
    
    WebElement value=driver.findElement(By.xpath("//td[text()='Price']/parent::tr/child::td[last()]/child::strong"));
    System.out.println(value.getText());
    
    String tovalue = value.getText();
	 int num1=new Integer(tovalue);
	 assertEquals(actvalue, num1);
	driver.quit();
}

}