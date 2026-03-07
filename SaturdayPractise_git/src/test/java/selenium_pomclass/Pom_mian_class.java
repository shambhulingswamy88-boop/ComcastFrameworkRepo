package selenium_pomclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pom_mian_class 
{
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Quick_start q=new Quick_start(driver);
		q.demo();
		Home_page p=new Home_page(driver);
		p.demo1("Shambhuling");
		p.demo2("shambhuling@gmail.com");
		p.demo3("shambhu@123");
	

	}

}
