package AssertionLearn;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class HardAssertion {
	
	@Test
	@Parameters(value= {"a","b"})
	public int add(int a, int b) {
		
		System.out.println("I am Runned");
		
	int sum = a+b;
	Assert.assertEquals(sum,10,"Expected One is Matching");
	return sum;	
	
	}
	
	@Test
	@Parameters(value= {"a","b","c"})
	public void addbyMultiply(int a, int b,int c) {
		System.out.println("Function Correct");
		int addition = add(a,b);
		Assert.assertEquals(addition*c, 60,"Expected addbyMulti is Matching");
				
	}
	
	@Test(dependsOnMethods = {"addbyMultiply"})
	public void calCulate() {
		System.out.println("Hi I am Calculate");
				
	}

}
