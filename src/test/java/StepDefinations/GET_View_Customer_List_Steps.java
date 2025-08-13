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
import java.util.List;

public class GET_View_Customer_List_Steps {
    Base api;
    Response res;

    @Given("Enter the base URI and GET View Customer list request")
    public void enter_the_base_uri_and_get_view_customer_list_request() {
        api = new Base();
        String accessToken = api.getAccessToken();
        res = api.viewCustomerList(accessToken);
    }

    @When("Validate the GET by ID response")
    public void validate_the_get_by_id_response() {
        // Validate status code
        Assert.assertEquals(res.getStatusCode(), 200, "View customer List failed");

        // Validate that response is a list with at least one customer
        List<Integer> customerIds = res.jsonPath().getList("customerId");
        Assert.assertNotNull(customerIds, "Customer ID list is null");
        Assert.assertTrue(customerIds.size() > 0, "Customer list is empty");

        // Validate required fields for each customer
        List<String> names = res.jsonPath().getList("customerName");
        List<String> mobiles = res.jsonPath().getList("customerMobile");
        List<String> emails = res.jsonPath().getList("customerEmail");
        List<String> addresses = res.jsonPath().getList("customeraddress");

        for (int i = 0; i < customerIds.size(); i++) {
            Assert.assertNotNull(customerIds.get(i), "Customer ID is null for index " + i);
            Assert.assertNotNull(names.get(i), "Customer Name is null for index " + i);
            Assert.assertNotNull(mobiles.get(i), "Customer Mobile is null for index " + i);
            Assert.assertNotNull(emails.get(i), "Customer Email is null for index " + i);
            Assert.assertNotNull(addresses.get(i), "Customer Address is null for index " + i);
        }
    }

    @Then("Log the GET by ID results")
    public void log_the_get_by_id_results() {
        StringBuilder logBuilder = new StringBuilder();
        logBuilder.append("===== GET View Customer List Logs =====\n")
                  .append("Timestamp: ").append(LocalDateTime.now()).append("\n")
                  .append("Status Code: ").append(res.getStatusCode()).append("\n")
                  .append("Customer List:\n");

        List<Integer> ids = res.jsonPath().getList("customerId");
        List<String> names = res.jsonPath().getList("customerName");
        List<String> mobiles = res.jsonPath().getList("customerMobile");
        List<String> emails = res.jsonPath().getList("customerEmail");
        List<String> addresses = res.jsonPath().getList("customeraddress");
        List<String> usernames = res.jsonPath().getList("customerUsername");
        List<String> passwords = res.jsonPath().getList("customerPassword");

        for (int i = 0; i < ids.size(); i++) {
            logBuilder.append("Customer ID: ").append(ids.get(i)).append("\n")
                      .append("Name: ").append(names.get(i)).append("\n")
                      .append("Mobile: ").append(mobiles.get(i)).append("\n")
                      .append("Email: ").append(emails.get(i)).append("\n")
                      .append("Address: ").append(addresses.get(i)).append("\n")
                      .append("Username: ").append(usernames.get(i)).append("\n")
                      .append("Password: ").append(passwords.get(i)).append("\n")
                      .append("----------------------------------\n");
        }

        // Print to console
        System.out.println(logBuilder.toString());

        // Save to log file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("target/get_customer_list_logs.txt", true))) {
            writer.write(logBuilder.toString());
        } catch (IOException e) {
            System.err.println("Error writing GET log to file: " + e.getMessage());
        }
    }
}
