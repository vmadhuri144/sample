package practicedatadriventesting;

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

public class AssignmentonPropertiesTest {
	public static void main(String[] args) throws IOException, InterruptedException {
		//read common data from property file
		FileInputStream pfis = new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\data\\commonndata.properties");
		Properties prop = new Properties();
		prop.load(pfis);
		String browser = prop.getProperty("browser");
		String time = prop.getProperty("timeouts");
		Long timeout = Long.parseLong(time);
		String url = prop.getProperty("url");
		String username = prop.getProperty("username");
		String password = prop.getProperty("password");
		//generate the random number
		Random random=new Random();
		int randomint=random.nextInt(1000);
		System.out.println(randomint);
		FileInputStream fis=new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\data\\testdata.xlsx");
		
		Workbook wb=WorkbookFactory.create(fis);
	
		Sheet sht=wb.getSheet("org");
		
		Row row=sht.getRow(1);
		
		String orgname=row.getCell(2).toString()+randomint;
		wb.close();
		// launch the browser
		WebDriver driver;

		if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();

		} else {
			driver = new ChromeDriver();
		}
		// maximize the window
		driver.manage().window().maximize();
		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
		// navigate to app
		driver.get(url);
		//read test script data from excel
		
		// identify user name and send test
		driver.findElement(By.name("user_name")).sendKeys(username);
		// identify password text field and enter text in it
		driver.findElement(By.name("user_password")).sendKeys(password);
		// identify login button and click on it
		driver.findElement(By.id("submitButton")).click();
		// click on organization module
		driver.findElement(By.linkText("Organizations")).click();
		// create new org
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		// fill the details and click on save btn
		driver.findElement(By.name("accountname")).sendKeys(orgname);
		
		Thread.sleep(2000);
		driver.findElement(By.name("button")).click();
		// navigate back to org page
		// driver.findElement(By.xpath("//a[text()='Organizations']")).click();
		Thread.sleep(2000);
		// verify org name in header of organization page
		WebElement orgi = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
		
		String text = orgi.getText();
		if (text.contains(orgname)) {
			System.out.println("new org is created");
		} else {
			System.out.println("new org is not created");
		}
		WebElement profile = driver.findElement(By.xpath("//img[contains(@src,'user')]"));
		// click on sign out btn
		Actions action = new Actions(driver);
		action.moveToElement(profile).perform();
		System.out.println("ok");
		driver.findElement(By.linkText("Sign Out")).click();

		Thread.sleep(2000);

		driver.quit();

}

}
