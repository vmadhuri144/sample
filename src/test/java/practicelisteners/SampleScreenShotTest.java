package practicelisteners;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SampleScreenShotTest {
@Test
public void sampleTest() throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.get("http://amazon.com");
	TakesScreenshot tk=(TakesScreenshot)driver;
	File src=tk.getScreenshotAs(OutputType.FILE);
	//File dest=new File("")
	FileUtils.copyFile(src, new File("./test.png"));
	
}
}
