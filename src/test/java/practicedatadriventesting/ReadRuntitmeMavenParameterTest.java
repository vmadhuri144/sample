package practicedatadriventesting;

import org.testng.annotations.Test;

public class ReadRuntitmeMavenParameterTest {
	@Test
	public void runtimeParameterTest() {
		String URL=System.getProperty("url");
		String BROWSER=System.getProperty("browser");
		String USERNAME=System.getProperty("username");
		String PASSWORD=System.getProperty("password");
		System.out.println("url is" +URL);
		System.out.println("browser is"+BROWSER);
		System.out.println("username is"+USERNAME);
		System.out.println("password is"+PASSWORD);
		
	}
}
