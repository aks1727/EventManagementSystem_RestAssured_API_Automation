package APITests;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClass.Base;
import io.restassured.response.Response;
import Utilities.DataProviderUtils;

public class POST_Add_Customer {
	Base api;
	
	@Test(dataProvider="validationData",dataProviderClass = DataProviderUtils.class)
	public void addCustomerTest(String customerId, String customerName,
                                String customerMobile, String customerEmail,
                                String customerAddress, String customerUsername,
                                String customerPassword,String isvalid){
		api = new Base();
		String accessToken = api.getAccessToken();
		Response response = api.addCustomer(accessToken, customerId, customerName, customerMobile, customerEmail, customerAddress, customerUsername, customerPassword);
		if(isvalid.equalsIgnoreCase("Valid")) {
			Assert.assertEquals(response.getStatusCode(), 200, "Adding Customer API failed for ID: " + customerId);
			System.out.println("valid data h bhai");
			Assert.assertTrue(response.asString().contains(customerName),
	                "Customer name not found in response for ID: " + customerId);

		}
		else{
			Assert.assertNotEquals(response.getStatusCode(), 200,"APi accepted invalid data");
		}
	}
}
