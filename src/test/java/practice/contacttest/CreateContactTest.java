package practice.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class CreateContactTest {
	//read data from property file
	@Test(groups="smoke")
	public void createcontacttest() throws IOException 
	{
	FileInputStream fis=new FileInputStream("./configAppData/commonndata.properties");
	Properties prop=new Properties();
	prop.load(fis);
	String Browser=prop.getProperty("browser");
	String Url=prop.getProperty("url");
	String Username=prop.getProperty("username");
	String Password=prop.getProperty("password");
	System.out.println(Username);
	System.out.println(Password);
	//launch the browser
	WebDriver driver;
	if(Browser.equals("firefox")){
		driver=new FirefoxDriver();
	}
	else if(Browser.equals("edge")) {
		driver=new EdgeDriver();
	}
	else{
		driver=new ChromeDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	Random random=new Random();
	int randomint=random.nextInt(1000);
	//read test script data from excel
	FileInputStream fis2=new FileInputStream("./testdata/testdata.xlsx");
	Workbook wk=WorkbookFactory.create(fis2);
	Sheet st=wk.getSheet("contact");
	Row r=st.getRow(4);
	String lastname=r.getCell(2).toString()+randomint;
	wk.close();
	driver.get(Url);
	System.out.println(Url);
	//step1:login to the app
	driver.findElement(By.name("user_name")).sendKeys(Username);
	driver.findElement(By.name("user_password")).sendKeys(Password);
	driver.findElement(By.id("submitButton")).click();
	//step 5:navigate to contact module
	driver.findElement(By.linkText("Contacts")).click();
	//step6:click on create contact module
	driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
	//step7:enter all the details and create new contact
	driver.findElement(By.name("lastname")).sendKeys(lastname);
	driver.findElement(By.xpath("//input[@class='crmButton small save']")).click();
	//verify the header text
	String verifypage=driver.findElement(By.className("dvHeaderText")).getText();
	if(verifypage.contains(lastname)) {
		System.out.println("navigated to contact page=====PASS");
	}
	else {
		System.out.println("not navigated to contact page======FAIL");
	}
	//SIGN OUT
	WebElement profileicon=driver.findElement(By.xpath("(//td[@valign='bottom'])[2]"));
	Actions act=new Actions(driver);
	act.moveToElement(profileicon).perform();
	driver.findElement(By.linkText("Sign Out")).click();
	//step5:logout
	driver.quit();
	System.out.println("done");
	
	}
	
}
