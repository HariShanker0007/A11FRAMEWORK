package test;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertDummy {

	@Test
	public void soft() {

		// SOFT ASSERT
		String actTitle = "facebook";
		System.out.println("===STARTED===");
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(actTitle, "Instagram");
		System.out.println("===ENDED===");
		soft.assertAll();
	}

	@Test
	public void hard() {
		// HARD ASSERT
		String actTitle2 = "facebook";
		System.out.println("===STARTED===");

		assertEquals(actTitle2, "Instagram");
		System.out.println("===ENDED===");

	}

//	if(title.equals("Instagram"))
//
//	{
//		System.out.println("Same Value");
//	}else
//	{
//		System.out.println("Not Same");

}
