package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;
import org.apache.poi.EncryptedDocumentException;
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
import org.testng.xml.XmlTest;

public class SeleniumTestReadDataFromXML {
	@Test
	public void ReadDataFromXMLTest(XmlTest test) throws InterruptedException, EncryptedDocumentException, IOException {
		//read common data from xml file
		String URL= test.getParameter("url");
		String BROWSER=test.getParameter("browser");
		String USERNAME= test.getParameter("username");
		String PASSWORD=test.getParameter("password");
		Random random = new Random();
		int randomint = random.nextInt(1000);
		// read test script data from excel file

		FileInputStream fis = new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\data\\testdata.xlsx");

		Workbook wb = WorkbookFactory.create(fis);

		Sheet sht = wb.getSheet("org");

		Row row = sht.getRow(1);

		String orgname = row.getCell(2).toString() + randomint;

		wb.close();

		// launch the browser
		WebDriver driver = null;

		// System.out.println(browser);
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();

		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new FirefoxDriver();
		}

		// maximize the window
		driver.manage().window().maximize();
		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		// navigate to an application
		driver.get(URL);

		// identify user name and send test
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		// identify password text field and enter text in it
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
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
