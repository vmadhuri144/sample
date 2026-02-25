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

public class CreateContactWithOrgTest {
@Test(groups="reg")
	public  void createcontactwithorgtest() throws IOException {
		//read data from property file
				FileInputStream fis=new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\data\\commonndata.properties");
				Properties prop=new Properties();
				prop.load(fis);
				String Browser=prop.getProperty("browser");
				String Url=prop.getProperty("url");
				String Username=prop.getProperty("username");
				String Password=prop.getProperty("password");
				System.out.println(Username);
				System.out.println(Password);
				//launch the browser
				WebDriver driver=null;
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
				FileInputStream fis2=new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\data\\testdata.xlsx");
				Workbook wk=WorkbookFactory.create(fis2);
				Sheet st=wk.getSheet("contact");
				Row r=st.getRow(7);
				String orgname=r.getCell(2).toString()+randomint;
				Row rr=st.getRow(7);
				String lastname=rr.getCell(3).toString()+randomint;
				wk.close();
				driver.get(Url);
			
				//step1:login to the app
				driver.findElement(By.name("user_name")).sendKeys(Username);

				driver.findElement(By.name("user_password")).sendKeys(Password);
				driver.findElement(By.id("submitButton")).click();
				//step2:navigate to organization module
				driver.findElement(By.linkText("Organizations")).click();
				//step3:click on create organization button
				driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
				//step4: enter all the details and create new organization
				driver.findElement(By.name("accountname")).sendKeys(orgname);
				driver.findElement(By.xpath("(//input[@type='button'])[1]")).click();
				//verify org page 
				String verifypage=driver.findElement(By.className("dvHeaderText")).getText();
				if(verifypage.contains(orgname)) {
					System.out.println("navigated to  org page=====PASS");

				}
				else {
					System.out.println("not navigated to org page======FAIL");
				}
				//step 5:navigate to contact module
				driver.findElement(By.linkText("Contacts")).click();
				//step6:click on create contact module
				driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
				//step7:enter all the details and create new contact
				driver.findElement(By.name("lastname")).sendKeys(lastname);
				//driver.findElement(By.xpath("//input[@class='crmButton small save']")).click();
				driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img[@src='themes/softed/images/select.gif']")).click();
				//switch to child window
				Set<String> set = driver.getWindowHandles();
				Iterator<String> it = set.iterator();
				while(it.hasNext()) {
					String windowid=it.next();
					driver.switchTo().window(windowid);
					String actUrl=driver.getCurrentUrl();
					if(actUrl.contains("module=Accounts")) {
						break;
					}
				}
				
				driver.findElement(By.id("search_txt")).sendKeys(orgname);
				driver.findElement(By.name("search")).click();
				driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();
			
				//switch to parent window
				Set<String> set2 = driver.getWindowHandles();
				Iterator<String> it2 = set2.iterator();
				while(it2.hasNext()) {
					String windowid=it2.next();
					driver.switchTo().window(windowid);
					String actUrl=driver.getCurrentUrl();
					if(actUrl.contains("Contacts&action")) {
						break;
					}
					
				}
				//driver.switchTo().defaultContent();
			
				
				driver.findElement(By.xpath("//input[@class='crmButton small save']")).click();
			
				//verify contact page
				String verifycontactpage=driver.findElement(By.className("dvHeaderText")).getText();
				if(verifycontactpage.contains(lastname)) {
					System.out.println("navigated to contact page=====PASS");

				}
				else {
					System.out.println("not navigated to contact page======FAIL");
				}
				
				//verify page contact created with org name
				
				String verifypage2=driver.findElement(By.id("mouseArea_Organization Name")).getText();
				if(verifypage2.trim().equals(orgname)) {
					System.out.println("created contact with org=====PASS");

				}
				else {
					System.out.println("not created contact with org======FAIL");
				}
				
				//sign out
				WebElement profileicon=driver.findElement(By.xpath("(//td[@valign='bottom'])[2]"));

				Actions act=new Actions(driver);

				act.moveToElement(profileicon).perform();
				driver.findElement(By.linkText("Sign Out")).click();
				driver.quit();
				

	}

}
