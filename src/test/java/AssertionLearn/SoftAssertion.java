package AssertionLearn;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	
	SoftAssert soft = new SoftAssert();
	
	@Test
	public void test1() {
		System.out.println("Test 1 Print");
		soft.assertEquals(5, 65,"Test 1 Error");
	}

	@Test
	public void test2() {
		System.out.println("Test 2 Prin");
		soft.assertEquals(5, 55,"Test 2 Error");
	}
	
	@Test
	public void test3() {
		System.out.println("Test 3 Prin");
		soft.assertEquals(5, 75,"Test 3 Error");
	}

	@AfterSuite
	public void destroy() {
		System.out.println("Test 3 Prin");
		soft.assertAll();
	}
	
}
