package prac;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertss {
	
	@Test
	public void hardAsserts() {
		String t1= "priya";
		String t2= "pradeep";	
		
//		if (t1.equals(t2)) {
//			System.out.println("Same");
//		} else {
//			System.out.println("Not Same");
//		}
//		Assert.assertEquals(t1, t2);
//		System.out.println("Value Same");
	}
	
	@Test
	public void softAsserts() {
		String t1= "priya";
		String t2= "pradeep";		
		SoftAssert soft= new SoftAssert();
		soft.assertEquals(t1, t2);
		System.out.println("Value Same");
		soft.assertAll();
	}
}
