package StepDefinations;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import org.testng.Assert;

import BaseClass.Base;
import Utilities.ExcelUtils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class POST_Add_Customer_steps {
	
	Base api;
	Response res;
	List<String> data;
	
	
	
	@Given("Enter the base URI and POST Add Customer request")
	public void enter_the_base_uri_and_post_add_customer_request() {
		api = new Base();
		String accessToken = api.getAccessToken();

    	String filePath = "src/test/resources/TestData/data.xlsx";
        String sheetName = "Sheet1";
		data = ExcelUtils.getRowData(filePath, sheetName, 1);
		res = api.addCustomer(accessToken, data.get(0), data.get(1),data.get(2), data.get(3),data.get(4),data.get(5),data.get(6));
	}
	
	@Given("Enter the base URI and POST Add Customer request for invalid data")
	public void enter_the_base_uri_and_post_add_customer_request_for_invalid_data() {
		api = new Base();
		String accessToken = api.getAccessToken();

    	String filePath = "src/test/resources/TestData/data.xlsx";
        String sheetName = "Sheet1";
		data = ExcelUtils.getRowData(filePath, sheetName, 5);
		res = api.addCustomer(accessToken, data.get(0), data.get(1),data.get(2), data.get(3),data.get(4),data.get(5),data.get(6));
	}

	@When("Validate the POST response")
	public void validate_the_post_response() {
	    // HTTP status
	    Assert.assertEquals(res.getStatusCode(), 200, "POST Add Customer failed");

	    // Extract list from JSON array
	    List<Integer> ids = res.jsonPath().getList("customerId");
	    List<String> names = res.jsonPath().getList("customerName");
	    List<String> mobiles = res.jsonPath().getList("customerMobile");
	    List<String> emails = res.jsonPath().getList("customerEmail");
	    List<String> addresses = res.jsonPath().getList("customeraddress");
	    List<String> usernames = res.jsonPath().getList("customerUsername");
	    List<String> passwords = res.jsonPath().getList("customerPassword");

	    boolean found = false;
	    for (int i = 0; i < ids.size(); i++) {
	        if (String.valueOf(ids.get(i)).equals(data.get(0)) &&
	            names.get(i).equals(data.get(1)) &&
	            mobiles.get(i).equals(data.get(2)) &&
	            emails.get(i).equals(data.get(3)) &&
	            addresses.get(i).equals(data.get(4)) &&
	            usernames.get(i).equals(data.get(5)) &&
	            passwords.get(i).equals(data.get(6))) {
	            found = true;
	            break;
	        }
	    }

	    Assert.assertTrue(found, "Customer from Excel not found in the POST response");
	}
	@When("Validate the POST response invalid data")
	public void validation_for_invalid_Data() {

	    Assert.assertEquals(res.getStatusCode(), 404, "POST Add Customer failed for invalid data it accepted the invalid data");
	}
	
	
	@Then("Log the POST results")
	public void log_the_post_results() {
	    List<Integer> ids = res.jsonPath().getList("customerId");
	    List<String> names = res.jsonPath().getList("customerName");
	    List<String> mobiles = res.jsonPath().getList("customerMobile");
	    List<String> emails = res.jsonPath().getList("customerEmail");
	    List<String> addresses = res.jsonPath().getList("customeraddress");
	    List<String> usernames = res.jsonPath().getList("customerUsername");
	    List<String> passwords = res.jsonPath().getList("customerPassword");

	    StringBuilder logBuilder = new StringBuilder();
	    logBuilder.append("===== POST Add Customer Logs =====\n")
	              .append("Timestamp: ").append(LocalDateTime.now()).append("\n")
	              .append("Status Code: ").append(res.getStatusCode()).append("\n")
	              .append("Customer List from Response:\n");

	    for (int i = 0; i < ids.size(); i++) {
	        boolean isMatch =
	            String.valueOf(ids.get(i)).equals(data.get(0)) &&
	            names.get(i).equals(data.get(1)) &&
	            mobiles.get(i).equals(data.get(2)) &&
	            emails.get(i).equals(data.get(3)) &&
	            addresses.get(i).equals(data.get(4)) &&
	            usernames.get(i).equals(data.get(5)) &&
	            passwords.get(i).equals(data.get(6));

	        logBuilder.append("\n--- Customer ").append(i + 1).append(" ---\n")
	                  .append("ID: ").append(ids.get(i)).append("\n")
	                  .append("Name: ").append(names.get(i)).append("\n")
	                  .append("Mobile: ").append(mobiles.get(i)).append("\n")
	                  .append("Email: ").append(emails.get(i)).append("\n")
	                  .append("Address: ").append(addresses.get(i)).append("\n")
	                  .append("Username: ").append(usernames.get(i)).append("\n")
	                  .append("Password: ").append(passwords.get(i)).append("\n");

	        if (isMatch) {
	            logBuilder.append("*** This is the customer from Excel ***\n");
	        }
	    }

	    logBuilder.append("==================================\n");

	    // Console output
	    System.out.println(logBuilder);

	    // File output
	    try (BufferedWriter writer = new BufferedWriter(new FileWriter("target/post_add_customer_logs.txt", true))) {
	        writer.write(logBuilder.toString());
	    } catch (IOException e) {
	        System.err.println("Error writing log to file: " + e.getMessage());
	    }
	}

}
