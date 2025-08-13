package StepDefinations;

import org.testng.Assert;
import BaseClass.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class DELETE_Customer_Steps {
    Base api;
    Response res;
    String customerId;

    @Given("Enter the base URI and DELETE Customer request {string}")
    public void enter_the_base_uri_and_delete_customer_request(String customerId) {
        this.customerId = customerId; // store for later use
        api = new Base();
        String token = api.getAccessToken();
        res = api.deleteCustomerById(token, customerId);
    }

    @When("Validate the DELETE response")
    public void validate_the_delete_response() {
        // Validate HTTP status
        Assert.assertEquals(res.getStatusCode(), 200, "Unexpected status code");

        
        String returnedName = res.jsonPath().getString("[0].customerName");
        Assert.assertNotNull(returnedName, "Customer name should be present in DELETE response");
    }
    
    @When("Validate the DELETE response for invalid data")
    public void validate_the_delete_response_for_invalid_data() {
    	Assert.assertEquals(res.getStatusCode(), 404, "When the customer id is wrong it is deleting some data from the backend ");
    }

    @Then("Log the DELETE results")
    public void log_the_delete_results() {
        StringBuilder logBuilder = new StringBuilder();
        logBuilder.append("----- DELETE Response Log -----\n")
                  .append("Timestamp: ").append(LocalDateTime.now()).append("\n")
                  .append("Status Code: ").append(res.getStatusCode()).append("\n")
                  .append("Customer ID: ").append(res.jsonPath().getInt("[0].customerId")).append("\n")
                  .append("Customer Name: ").append(res.jsonPath().getString("[0].customerName")).append("\n")
                  .append("Customer Mobile: ").append(res.jsonPath().getString("[0].customerMobile")).append("\n")
                  .append("Customer Email: ").append(res.jsonPath().getString("[0].customerEmail")).append("\n")
                  .append("Customer Address: ").append(res.jsonPath().getString("[0].customeraddress")).append("\n")
                  .append("Customer Username: ").append(res.jsonPath().getString("[0].customerUsername")).append("\n")
                  .append("Customer Password: ").append(res.jsonPath().getString("[0].customerPassword")).append("\n")
                  .append("--------------------------------\n\n");

        // Print to console
        System.out.print(logBuilder.toString());

        // Append to file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("target/delete_customer_logs.txt", true))) {
            writer.write(logBuilder.toString());
        } catch (IOException e) {
            System.err.println("Error writing DELETE log to file: " + e.getMessage());
        }
    }
}
