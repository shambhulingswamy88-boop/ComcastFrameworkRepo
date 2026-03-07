package back_T0_Bench;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestScriptBlog 
{
@Test
public void launch()
{
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	JavascriptExecutor jse=(JavascriptExecutor)driver;
	jse.executeScript("window.scrollBy(0,3200);");
	SearchContext shadowhost = driver.findElement(By.id("shadow_host")).getShadowRoot();
	WebElement x=shadowhost.findElement(By.cssSelector("a[href='https://www.pavantestingtools.com/']"));
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].click();",x);
	driver.navigate().back();

	String parent =driver.getWindowHandle();
	Set<String> child = driver.getWindowHandles();
	for(String all : child)
	{
	driver.switchTo().window(all);
	String Title=driver.findElement(By.xpath("//h1[@class='title']")).getText();
	System.out.println(Title);
	driver.navigate().back();
	
	WebElement value = driver.findElement(By.cssSelector("input[type=text]"));
	value.sendKeys("SDET-QA Blog");
	JavascriptExecutor  jse1= (JavascriptExecutor) driver;
	jse1.executeScript("arguments[0].value='SDET-QA Blog'",value);
	

	}
}

}
