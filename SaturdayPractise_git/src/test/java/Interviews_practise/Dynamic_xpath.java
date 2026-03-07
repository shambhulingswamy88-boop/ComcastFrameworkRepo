package Interviews_practise;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_xpath 
{
	public static void main(String[] args) {
		String productname="Cauliflower - 1 Kg";
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement name = driver.findElement(By.xpath("//h4[text()='"+productname+"']"));
	System.out.println(name.getText());
	
	WebElement price = driver.findElement(By.xpath("//h4[text()='"+productname+"']/ancestor::div[@class='product']/descendant::p[@class='product-price']"));
	System.out.println(price.getText());
	
	 String SingleQuantityPrice = price.getText();
	 System.out.println("ENTER THE QUANTITY");
	 Scanner sc=new Scanner(System.in);
	int scanner = sc.nextInt();
	 
	 int ConvertedvalueInNum=new Integer(SingleQuantityPrice);
	int ExpectedValue = ConvertedvalueInNum*scanner;
	
	WebElement increaseQuantityButton = driver.findElement(By.xpath("//h4[text()='"+productname+"']/ancestor::div[@class='product']/descendant::div[@class='stepper-input']/child::a[@class='increment']"));
	for(int i=1;i<scanner;i++)
	{
		increaseQuantityButton.click();
	}
	//click.click();
	//click.click();
	

	WebElement add_to_cart = driver.findElement(By.xpath("//h4[text()='"+productname+"']/ancestor::div[@class='product']/descendant::div[@class='product-action']/child::button"));
	add_to_cart.click();
	
	 WebElement ActualvalueInString = driver.findElement(By.xpath("//td[text()='Price']/parent::tr/td[last()]/strong"));
	
	String tovalue = ActualvalueInString.getText();
	 int ActualPrice=new Integer(tovalue);
	 
	 System.out.println("ActualPrice "+ActualPrice);
	 System.out.println("ExpectedValue "+ExpectedValue);
	 assertEquals(ActualPrice, ExpectedValue);
	 //assertEquals(ActualPrice, ExpectedValue);
	driver.quit();
	}

}
