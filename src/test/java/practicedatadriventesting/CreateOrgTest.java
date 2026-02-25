package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateOrgTest {
	public static void main(String[] args) throws IOException {
		//step1:get the java representation object of pysical file
		FileInputStream fis=new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\data\\commonndata.properties");
		//step2 : using properties class,load all the keys
		Properties prop=new Properties();
		prop.load(fis);
		String username = prop.getProperty("username");
		
		String password=prop.getProperty("password");
		String url=prop.getProperty("url");
		String browser=prop.getProperty("browser");
		
		//step3:get the value based on key
		//launch the browser
		WebDriver driver=null;
		
		System.out.println(browser);
		if(browser.equals("chrome")) {
		    driver=new ChromeDriver();
			
		}
		else if(browser.equals("edge")) {
			driver=new EdgeDriver();
		}
		else {
		driver=new FirefoxDriver();
		}
		
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		//navigate to an application
		driver.get(url);
		
		//identify user name and send test
		System.out.println(url);
		driver.findElement(By.name("user_name")).sendKeys(username);
		//identify password text field and enter text in it
		driver.findElement(By.name("user_password")).sendKeys(password);
		//identify login button and click on it
		driver.findElement(By.id("submitButton")).click();
		//click on organization module
		driver.findElement(By.linkText("Organizations")).click();
		driver.quit();
		
			
		
	}
}
