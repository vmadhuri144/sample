package practice.testng;

import org.testng.annotations.Test;

public class ContactTest {
	@Test(priority = 1)
	public void createContactTest() {
		
		System.out.println("createcontact");
	}
	@Test(priority = 2)
	public void modifyContactTest() {
		System.out.println("modifycontact");
	}
	@Test(priority = 3)
	public void deleteContactTest() {
		System.out.println("deletecontact");
	}

}
