package practiceAssertions;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertiontest {
	@Test
	public void ExampleForHardAssert() {
		String exp_value="java";
		String act_value="mava";
		
		Reporter.log("1",true);
		Reporter.log("2",true);
		//Assert.assertEquals(exp_value, act_value);
		Reporter.log("3",true);
		Reporter.log("4",true);
		Reporter.log("5",true);
	}
	
		@Test
		public void ExampleForSoftAssert() {
			SoftAssert assertObj=new SoftAssert();
			String exp_value="java";
			String act_value="mava";
			Reporter.log("1",true);
			Reporter.log("2",true);
			assertObj.assertEquals(exp_value, act_value);
			Reporter.log("3",true);
			Reporter.log("4",true);
			Reporter.log("5",true);
			assertObj.assertAll();
		}

}
