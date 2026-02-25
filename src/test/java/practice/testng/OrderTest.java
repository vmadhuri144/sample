package practice.testng;

import org.testng.annotations.Test;

public class OrderTest {
	@Test(invocationCount=8)
	public void createOrderTest() {
		System.out.println("Execute createorderTest====>123");
	}
	
		@Test(dependsOnMethods = "createOrderTest",enabled=false)
		public void billingAnOrderTest() {
			System.out.println("Execute billinganOderTest====>123");
		}
}
