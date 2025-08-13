package StepDefinations;

import BaseClass.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class GET_ViewCustomerByMobileSteps {
	
    Base api;
    Response res;
	
    @Given("Enter the base URI and GET View Customer by Mobile request {string}")
    public void enter_the_base_uri_and_get_view_customer_by_mobile_request(String mobile) {
        api = new Base();
        String token = api.getAccessToken();
        res = api.viewCustomerByMobile(token, mobile);
    }

    @When("Validate the GET List response")
    public void validate_the_get_list_response() {
        // Validate HTTP status
        Assert.assertEquals(res.getStatusCode(), 200, "GET by Mobile request failed");

        // Validate required fields
        Integer id = res.jsonPath().getInt("customerId");
        String name = res.jsonPath().getString("customerName");
        String mobile = res.jsonPath().getString("customerMobile");
        String email = res.jsonPath().getString("customerEmail");
        String address = res.jsonPath().getString("customeraddress");
        String username = res.jsonPath().getString("customerUsername");
        String password = res.jsonPath().getString("customerPassword");

        Assert.assertNotNull(id, "Customer ID is null");
        Assert.assertNotNull(name, "Customer Name is null");
        Assert.assertNotNull(mobile, "Customer Mobile is null");
        Assert.assertNotNull(email, "Customer Email is null");
        Assert.assertNotNull(address, "Customer Address is null");
        Assert.assertNotNull(username, "Customer Username is null");
        Assert.assertNotNull(password, "Customer Password is null");
    }

    @Then("Log the GET List results")
    public void log_the_get_list_results() {
        // Prepare log
        StringBuilder logBuilder = new StringBuilder();
        logBuilder.append("===== GET Customer By Mobile Logs =====\n")
                  .append("Timestamp: ").append(LocalDateTime.now()).append("\n")
                  .append("Status Code: ").append(res.getStatusCode()).append("\n")
                  .append("Customer Details:\n")
                  .append("ID: ").append(res.jsonPath().getInt("customerId")).append("\n")
                  .append("Name: ").append(res.jsonPath().getString("customerName")).append("\n")
                  .append("Mobile: ").append(res.jsonPath().getString("customerMobile")).append("\n")
                  .append("Email: ").append(res.jsonPath().getString("customerEmail")).append("\n")
                  .append("Address: ").append(res.jsonPath().getString("customeraddress")).append("\n")
                  .append("Username: ").append(res.jsonPath().getString("customerUsername")).append("\n")
                  .append("Password: ").append(res.jsonPath().getString("customerPassword")).append("\n")
                  .append("=======================================\n");

        // Print to console
        System.out.println(logBuilder.toString());

        // Save to file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("target/get_customer_by_mobile_logs.txt", true))) {
            writer.write(logBuilder.toString());
        } catch (IOException e) {
            System.err.println("Error writing log to file: " + e.getMessage());
        }
    }
}
