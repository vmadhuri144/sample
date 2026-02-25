package practice.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContact_DP_Test {
	@Test(dataProvider="getdata")
	public void createContact(String firstName,String Lastname) {
		System.out.println("firstname is :" + firstName + ", lastname is:"+Lastname);
	}
	
	@DataProvider
	public Object[][] getdata() {
		Object[][] obj=new Object[3][2];
		obj[0][0]="madhuri1";
		obj[0][1]="vitta1";
		obj[1][0]="madhuri2";
		obj[1][1]="vitta2";
		obj[2][0]="madhuri3";
		obj[2][1]="vitta3";
		
	return obj;	
	}

}
