package practice.contacttest;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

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

public class CreateContactWithSupportTest {
	
@Test(groups="reg")
	
		public void createContactwithSupportdate() throws IOException {
			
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
				FileInputStream fis2=new FileInputStream("./testdata/testdata.xlsx");
				Workbook wk=WorkbookFactory.create(fis2);
				Sheet st=wk.getSheet("org");
				Row r=st.getRow(1);
				String orgname=r.getCell(2).toString()+randomint;
				Row rr=st.getRow(7);
				String phonenumber=rr.getCell(3).getStringCellValue();
				//Long phonenum=Long.parseLong(phonenumber);
				wk.close();
				driver.get(Url);
				System.out.println(Url);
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
				driver.findElement(By.id("phone")).sendKeys(phonenumber);
				driver.findElement(By.xpath("(//input[@type='button'])[1]")).click();
				//verify the org is created or not
				String verifypage=driver.findElement(By.className("dvHeaderText")).getText();
				if(verifypage.contains(orgname)) {
					System.out.println("navigated to org page");

				}
				else {
					System.out.println("not navigated to org page");
				}
				String verifyphonenumber=driver.findElement(By.id("dtlview_Phone")).getText();
				if(verifyphonenumber.equals(phonenumber)) {
					System.out.println(orgname+ "org is created with phonenumber"+ phonenumber+"=========PASS");
				}
				else
				{
					System.out.println(orgname+ " org is NOT created  with phonenumber=========FAIL");
				}
				WebElement profileicon=driver.findElement(By.xpath("(//td[@valign='bottom'])[2]"));

				Actions act=new Actions(driver);

				act.moveToElement(profileicon).perform();
				driver.findElement(By.linkText("Sign Out")).click();
				//step5:logout
				driver.quit();
				System.out.println("done");
			}

		}




