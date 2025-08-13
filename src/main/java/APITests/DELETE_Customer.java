package APITests;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Base;
import Utilities.DataProviderUtils;
import io.restassured.response.Response;

public class DELETE_Customer {
	Base api ;
	
	@Test(dataProvider="requiredData",dataProviderClass = DataProviderUtils.class)
	public void deleteCustomerByIdTest(String customerId) {
		api = new Base();
		System.out.println(customerId);
		String token = api.getAccessToken();
		
		Response res = api.deleteCustomerById(token, customerId);
		
		Assert.assertEquals(res.getStatusCode(), 200,"Delete with customer id api failed");
	}
}
