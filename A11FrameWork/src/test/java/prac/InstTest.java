package prac;

import org.testng.annotations.Test;

import base.BaseClass;

public class InstTest extends BaseClass {

	@Test(invocationCount = 5)
	public void instaLogin() {
		System.out.println("Insta Login Successfull");
	}

	@Test
	public void fbLogin() {
		System.out.println("FB Login Successfull");
	}
}
