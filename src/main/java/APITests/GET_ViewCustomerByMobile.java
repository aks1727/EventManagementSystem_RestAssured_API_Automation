package APITests;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Base;
import Utilities.DataProviderUtils;
import io.restassured.response.Response;

public class GET_ViewCustomerByMobile {
	Base api;
	
	@Test(dataProvider="requiredData",dataProviderClass = DataProviderUtils.class)
	public void viewCustomerByMobileTest(String customerMobile) {
		api = new Base();
		String token = api.getAccessToken();
		
		Response res = api.viewCustomerByMobile(token, customerMobile);
		
		Assert.assertEquals(res.getStatusCode(), 200,"View customer by mobile api failed");
	}
}
