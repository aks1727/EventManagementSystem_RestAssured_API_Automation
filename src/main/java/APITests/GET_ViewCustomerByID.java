package APITests;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Base;
import Utilities.DataProviderUtils;
import io.restassured.response.Response;

public class GET_ViewCustomerByID {
	
	Base api;
	
	@Test(dataProvider="requiredData",dataProviderClass = DataProviderUtils.class)
	public void viewCustomerByIdTest(String customerId,String isvalid) {
		api = new Base();
		String token = api.getAccessToken();
		Response res = api.viewCustomerById(token, customerId);
		if(isvalid.equalsIgnoreCase("valid"))Assert.assertEquals(res.getStatusCode(), 200,"View customer by id api failed");
		else {
			 if(res.getStatusCode() == 404) Assert.assertEquals(res.getStatusCode(), 404,"View customer by id api failed for invalid data");
			 else Assert.assertEquals(res.getStatusCode(), 204,"View customer by id api failed for invalid data");
		}
		
	}

}
