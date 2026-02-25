package practiceAssertions;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageVerificationTest {
	@Test
	public void HomePageVerificationTest(Method mtd) {
	System.out.println(mtd.getName()+"is started");
	String exppage="Home page";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("http://localhost:8888/");
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("srikanth");
	driver.findElement(By.id("submitButton")).click();
	//verify page
	String actpage=driver.findElement(By.xpath("//a[contains(text(),'Home')]")).getText();
	Assert.assertEquals(actpage, exppage);
	
	driver.quit();
	System.out.println(mtd.getName()+"is ended");
	
	}

@Test
public void HomepageLogoVerificationTest(Method mtd) {
	System.out.println(mtd.getName()+"is started");
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("http://localhost:8888/");
	driver.findElement(By.name("user_name")).sendKeys("admin");
	driver.findElement(By.name("user_password")).sendKeys("srikanth");
	driver.findElement(By.id("submitButton")).click();
	//identify logo
	boolean status=driver.findElement(By.xpath("//img[@title='vtiger-crm-logo.gif']")).isEnabled();
	Assert.assertTrue(status);
	
	driver.quit();
	
	System.out.println(mtd.getName()+"is ended");
}
}
