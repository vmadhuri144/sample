package practicedatadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SampleDataDrivenTesting {
	public static void main(String[] args) throws IOException {
		//step1:get the java representation object of pysical file
		FileInputStream fis=new FileInputStream("C:\\Users\\LENOVO\\OneDrive\\Desktop\\commondata.properties");
		//step2 : using properties class,load all the keys
		Properties prop=new Properties();
		prop.load(fis);
		//step3:get the value based on key
		System.out.println(prop.getProperty("browser"));
		System.out.println(prop.getProperty("url"));
		
	}
 
}
