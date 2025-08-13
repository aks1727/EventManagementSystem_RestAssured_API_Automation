package BaseClass;

import static io.restassured.RestAssured.given;

import Utilities.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Base {

    public static ConfigManager conf;
    static {
        conf = new ConfigManager();
        RestAssured.baseURI = conf.getProperty("baseURI"); 
    }


 // Get Access Token
    public String getAccessToken() {
        Response response = given()
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("grant_type", "client_credentials")
                .formParam("client_id", "soap-test")
                .formParam("client_secret", "tE2HfYI5z4BhX7R8pimTrxzMLsueUG27")
                .post(conf.getProperty("authURI"));

        // Extract token from JSON
        String accessToken = response.jsonPath().getString("access_token");
//        System.out.println("Access Token: " + accessToken);
        return accessToken;
    }


    // Add Customer
    public Response addCustomer(String token, String customerId, String customerName,
                                String customerMobile, String customerEmail,
                                String customerAddress, String customerUsername,
                                String customerPassword) {

        // Remove .0 if passed from Excel as double string
        if (customerId != null && customerId.contains(".")) {
            customerId = customerId.replaceAll("\\.0$", "");
        }

        return given()
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("customerId", customerId)
                .formParam("customerName", customerName)
                .formParam("customerMobile", customerMobile)
                .formParam("customerEmail", customerEmail)
                .formParam("customeraddress", customerAddress)
                .formParam("customerUsername", customerUsername)
                .formParam("customerPassword", customerPassword)
                .post("/addCustomer");
    }

    // View Customers List
    public Response viewCustomerList(String token) {
        return given()
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + token)
                .get("/viewCustomerList");
    }

    // View Customer By ID
    public Response viewCustomerById(String token, String customerId) {
        return given()
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + token)
                .pathParam("customerId", customerId)
                .get("/viewCustomerById/{customerId}");
    }

    // View Customer By Mobile
    public Response viewCustomerByMobile(String token, String mobile) {
        return given()
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + token)
                .pathParam("mobile", mobile)
                .get("/viewCustomerByMobile/{mobile}");
    }

    // Delete Customer By ID
    public Response deleteCustomerById(String token, String customerId) {
        return given()
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + token)
                .pathParam("customerId", customerId)
                .delete("/deleteCustomerById/{customerId}");
    }
}
