package APITests;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Base;
import io.restassured.response.Response;

public class GET_View_Customer_List {
	Base api;
	
	@Test
	void viewCustomerListTest() {
		api = new Base();
		String accessToken = api.getAccessToken();
		Response res = api.viewCustomerList(accessToken);
		Assert.assertEquals(res.getStatusCode(),200,"View customer List failed");
		
	}
}
