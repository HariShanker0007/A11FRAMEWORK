package test;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DummyDataProviderTest {

	@Test(dataProvider = "details")
	public void dataReadingFromDataProvider(String un, String pw) {
		System.out.println(un + "===" + pw);
	}

	@DataProvider
	public Object[][] details() {
		Object[][] obj = new Object[4][2];

		obj[0][0] = "Gopalan";
		obj[0][1] = "Gopalan@123";
		obj[1][0] = "Aarthi";
		obj[1][1] = "Aarthi@123";
		obj[2][0] = "Jasumathi";
		obj[2][1] = "Jasumathi@123";
		obj[3][0] = "Jasumathi";
		obj[3][1] = "Jasumathi@123";

		return obj;
	}

}
