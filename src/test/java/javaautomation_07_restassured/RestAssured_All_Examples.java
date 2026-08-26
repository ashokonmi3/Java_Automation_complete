package javaautomation_07_restassured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.io.File;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.Cookie;
import io.restassured.response.Response;

//import io.restassured.http.Cookie;
//import io.restassured.response.Response;
//import static io.restassured.RestAssured.*;
//import static org.hamcrest.Matchers.*;
//
//import java.util.Map;
//import org.testng.annotations.Test;
//import static org.hamcrest.Matchers.equalTo;
//import io.restassured.response.Response;
//import static io.restassured.RestAssured.given;
//import static org.hamcrest.Matchers.*;

public class RestAssured_All_Examples {

	/*
	 * ===================================================== COMMON DATA
	 * =====================================================
	 * 
	 * API_KEY
	 * 
	 * ReqRes API requires x-api-key header. Without this key, the API may return
	 * 401 Unauthorized.
	 * 
	 * BASE_URL
	 * 
	 * Base URL is the common starting URL of the API.
	 * 
	 * Example:
	 * 
	 * Full URL: https://reqres.in/api/users/2
	 * 
	 * Base URL: https://reqres.in/api
	 * 
	 * Endpoint: /users/2
	 * 
	 */

	private static final String API_KEY = "reqres_62136315eed144feac593fd096d86ab1";
	private static final String BASE_URL = "https://reqres.in/api";

	/*
	 * ===================================================== EXAMPLE 1: FIRST GET
	 * REQUEST =====================================================
	 * 
	 * Concept:
	 * 
	 * GET request is used to fetch data from server.
	 * 
	 * Real-world examples:
	 * 
	 * 1. Open Amazon and search for mobile phones. The app fetches product list.
	 * 
	 * 2. Open Swiggy and search for restaurants. The app fetches restaurant list.
	 * 
	 * 3. Open banking app and check balance. The app fetches account balance.
	 * 
	 * GET should only read data. It should not create, update, or delete data.
	 * 
	 * REST Assured flow:
	 * 
	 * given() Prepare request
	 * 
	 * when() Send request
	 * 
	 * then() Validate response
	 * 
	 * Expected Status Code:
	 * 
	 * 200 OK
	 * 
	 */
//
//	@Test
//	public void example01_firstGetRequest() {
//
//		given().header("x-api-key", API_KEY)
//
//				.when().get("https://reqres.in/api/users?page=2")
//
//				.then().statusCode(200);
//	}

	/*
	 * ===================================================== EXAMPLE 2: REQUEST AND
	 * RESPONSE LOGGING =====================================================
	 * 
	 * Concept:
	 * 
	 * Logging helps us see what is sent and what is received.
	 * 
	 * Request log shows: - Method - URL - Headers - Body
	 * 
	 * Response log shows: - Status code - Headers - Response body
	 * 
	 * Why logging is useful:
	 * 
	 * 1. To debug failed test cases 2. To verify correct URL is called 3. To verify
	 * correct headers are passed 4. To check actual response from server
	 * 
	 * In real projects, logging is very important because API failures are not
	 * visible like UI failures.
	 * 
	 */
//
//	@Test
//	public void example02_loggingRequestAndResponse() {
//
//		given().header("x-api-key", API_KEY).log().all()
//
//				.when().get("https://reqres.in/api/users?page=2")
//
//				.then().log().all().statusCode(200);
//	}

	/*
	 * ===================================================== EXAMPLE 3: QUERY
	 * PARAMETER =====================================================
	 * 
	 * Concept:
	 * 
	 * Query parameters are used to send extra information in the URL.
	 * 
	 * Example URL:
	 * 
	 * https://reqres.in/api/users?page=2
	 * 
	 * Here:
	 * 
	 * page is parameter name 2 is parameter value
	 * 
	 * Query parameter starts after question mark ?
	 * 
	 * Example:
	 * 
	 * ?page=2
	 * 
	 * Real-world examples:
	 * 
	 * Search products by category:
	 * 
	 * /products?category=mobile
	 * 
	 * Search employee by department:
	 * 
	 * /employees?department=QA
	 * 
	 * Search users from page 2:
	 * 
	 * /users?page=2
	 * 
	 * In REST Assured, instead of hardcoding ?page=2, we use queryParam().
	 * 
	 * This is cleaner and easier to maintain.
	 * 
	 */

//	@Test
//	public void example03_queryParameter() {
//
//		given().header("x-api-key", API_KEY).queryParam("page", 2)
//
//				.when().get("https://reqres.in/api/users")
//
//				.then().statusCode(200).log().all();
//	}

	/*
	 * ===================================================== EXAMPLE 4: PATH
	 * PARAMETER =====================================================
	 * 
	 * Concept:
	 * 
	 * Path parameter is part of the URL path.
	 * 
	 * Example URL:
	 * 
	 * https://reqres.in/api/users/2
	 * 
	 * Here 2 is user id.
	 * 
	 * It identifies a specific resource.
	 * 
	 * Query parameter example:
	 * 
	 * /users?page=2
	 * 
	 * Path parameter example:
	 * 
	 * /users/2
	 * 
	 * Difference:
	 * 
	 * Query parameter is usually used for filtering, searching, sorting, or
	 * pagination.
	 * 
	 * Path parameter is usually used to identify one specific resource.
	 * 
	 * Real-world examples:
	 * 
	 * /employees/101 Get employee with id 101
	 * 
	 * /orders/5001 Get order with id 5001
	 * 
	 * /students/15 Get student with id 15
	 * 
	 */

//	@Test
//	public void example04_pathParameter() {
//
//		given().header("x-api-key", API_KEY).pathParam("id", 2)
//
//				.when().get("https://reqres.in/api/users/{id}")
//
//				.then().statusCode(200).log().all();
//	}

	/*
	 * ===================================================== EXAMPLE 5: STATUS CODE
	 * VALIDATION =====================================================
	 * 
	 * Concept:
	 * 
	 * Status code tells result of the API request.
	 * 
	 * Common status codes:
	 * 
	 * 200 OK Request successful.
	 * 
	 * 201 Created New data created successfully.
	 * 
	 * 204 No Content Request successful but response body is empty.
	 * 
	 * 400 Bad Request Request data is invalid.
	 * 
	 * 401 Unauthorized Authentication is missing or invalid.
	 * 
	 * 403 Forbidden User is authenticated but not allowed.
	 * 
	 * 404 Not Found Requested resource is not available.
	 * 
	 * 500 Internal Server Error Server-side error.
	 * 
	 * In API testing, status code validation is the first and most basic
	 * validation.
	 * 
	 */

//	@Test
//	public void example05_statusCodeValidation() {
//
//		given().header("x-api-key", API_KEY)
//
//				.when().get("https://reqres.in/api/users/2")
//
//				.then().statusCode(200);
//	}

	/*
	 * ===================================================== EXAMPLE 6: RESPONSE
	 * BODY VALIDATION =====================================================
	 * 
	 * Concept:
	 * 
	 * Response body contains actual data returned by API.
	 * 
	 * Example response:
	 * 
	 * { "data": { "id": 2, "email": "janet.weaver@reqres.in", "first_name": "Janet"
	 * } }
	 * 
	 * To validate value inside JSON, we use JSON path.
	 * 
	 * JSON Path examples:
	 * 
	 * data.id data.email data.first_name
	 * 
	 * What are we validating here?
	 * 
	 * 1. User id should be 2 2. Email should match expected email 3. First name
	 * should be Janet
	 * 
	 * In real projects, body validation confirms that API returned correct business
	 * data. Need to import this import static org.hamcrest.Matchers.*;
	 * 
	 * https://reqres.in/api/users/2?api_key=reqres_62136315eed144feac593fd096d86ab1
	 */

//	@Test
//	public void example06_bodyValidation() {
//
//		given().header("x-api-key", API_KEY)
//
//				.when().get("https://reqres.in/api/users/2")
//
//				.then().statusCode(200).body("data.id", equalTo(2))
//				.body("data.email", equalTo("janet.weaver@reqres.in")).body("data.first_name", equalTo("Janet"));
//	}

	/*
	 * ===================================================== EXAMPLE 7: HEADER
	 * VALIDATION =====================================================
	 * 
	 * Concept:
	 * 
	 * Headers contain additional information about request and response.
	 * 
	 * Request headers examples:
	 * 
	 * Content-Type Accept Authorization x-api-key
	 * 
	 * Response headers examples:
	 * 
	 * Content-Type Server Date Cache-Control
	 * 
	 * Content-Type tells what type of response is returned.
	 * 
	 * Example:
	 * 
	 * application/json
	 * 
	 * This means response body is JSON.
	 * 
	 * In API testing, we validate headers when we want to confirm response format,
	 * security information, cache behavior, or content type.
	 * 
	 */
//	import static org.hamcrest.Matchers.*;

//	@Test
//	public void example07_headerValidation() {
//
//		given().header("x-api-key", API_KEY)
//
//				.when().get("https://reqres.in/api/users/2")
//
//				.then().statusCode(200).header("Content-Type", containsString("application/json"));//// import static
//																									//// org.hamcrest.Matchers.*;
//
//	}
	/*
	 * ===================================================== EXAMPLE 8: POST REQUEST
	 * =====================================================
	 * 
	 * Concept:
	 * 
	 * POST request is used to create new data on the server.
	 * 
	 * Real-world examples:
	 * 
	 * 1. New user registration 2. Create new employee 3. Place new order 4. Submit
	 * contact form 5. Add new product
	 * 
	 * Important parts of POST request:
	 * 
	 * 1. URL 2. Headers 3. Request body 4. POST method 5. Expected status code
	 * 
	 * Request body:
	 * 
	 * POST request usually sends data to server.
	 * 
	 * Example:
	 * 
	 * { "name": "Ashok", "job": "Trainer" }
	 * 
	 * Content-Type:
	 * 
	 * When we send JSON body, we must tell server that request body is JSON.
	 * 
	 * Header:
	 * 
	 * Content-Type : application/json
	 * 
	 * Expected Status Code:
	 * 
	 * 201 Created
	 * 
	 */

//	@Test
//	public void example08_postRequest() {
//
//		String requestBody = "{\"name\":\"Ashok\",\"job\":\"Trainer\"}";
//
//		given().header("x-api-key", API_KEY).header("Content-Type", "application/json").body(requestBody)
//
//				.when().post("https://reqres.in/api/users")
//
//				.then().statusCode(201).log().all();
//	}

	/*
	 * ===================================================== EXAMPLE 9: PUT REQUEST
	 * =====================================================
	 * 
	 * Concept:
	 * 
	 * PUT request is used to update existing data.
	 * 
	 * Usually PUT means complete update.
	 * 
	 * Real-world examples:
	 * 
	 * 1. Update complete employee profile 2. Update full address 3. Update product
	 * details 4. Update user account information
	 * 
	 * Example:
	 * 
	 * Existing user:
	 * 
	 * { "name": "Ashok", "job": "Trainer" }
	 * 
	 * Updated user:
	 * 
	 * { "name": "Ashok", "job": "Automation Manager" }
	 * 
	 * Important point:
	 * 
	 * PUT is normally used when we send complete updated data.
	 * 
	 * Expected Status Code:
	 * 
	 * 200 OK
	 * 
	 */
//
//	@Test
//	public void example09_putRequest() {
//
//		String requestBody = "{\"name\":\"Ashok\",\"job\":\"Automation Manager\"}";
//
//		given().header("x-api-key", API_KEY).header("Content-Type", "application/json").body(requestBody)
//
//				.when().put("https://reqres.in/api/users/2")
//
//				.then().statusCode(200).log().all();
//	}

	/*
	 * ===================================================== EXAMPLE 10: PATCH
	 * REQUEST =====================================================
	 * 
	 * Concept:
	 * 
	 * PATCH request is used to partially update existing data.
	 * 
	 * Difference between PUT and PATCH:
	 * 
	 * PUT: Complete update
	 * 
	 * PATCH: Partial update
	 * 
	 * Real-world examples:
	 * 
	 * 1. Update only phone number 2. Update only email 3. Update only job title 4.
	 * Update only address line
	 * 
	 * Example:
	 * 
	 * Existing user:
	 * 
	 * { "name": "Ashok", "job": "Trainer" }
	 * 
	 * PATCH body:
	 * 
	 * { "job": "Senior Trainer" }
	 * 
	 * Only job is updated.
	 * 
	 * Expected Status Code:
	 * 
	 * 200 OK
	 * 
	 */

//	@Test
//	public void example10_patchRequest() {
//		String requestBody = "{\"job\":\"Senior Trainer\"}";
//
//		given().header("x-api-key", API_KEY).header("Content-Type", "application/json").body(requestBody)
//
//				.when().patch("https://reqres.in/api/users/2")
//
//				.then().statusCode(200).log().all();
//	}

	/*
	 * ===================================================== EXAMPLE 11: DELETE
	 * REQUEST =====================================================
	 * 
	 * Concept:
	 * 
	 * DELETE request is used to delete existing data.
	 * 
	 * Real-world examples:
	 * 
	 * 1. Delete employee record 2. Delete cart item 3. Delete address 4. Delete
	 * saved card 5. Delete uploaded file
	 * 
	 * Important point:
	 * 
	 * Many DELETE APIs return status code 204.
	 * 
	 * 204 means:
	 * 
	 * Request successful, but response body is empty.
	 * 
	 * Expected Status Code:
	 * 
	 * 204 No Content
	 * 
	 */

//	@Test
//	public void example11_deleteRequest() {
//
//		given().header("x-api-key", API_KEY)
//
//				.when().delete("https://reqres.in/api/users/2")
//
//				.then().statusCode(204).log().all();
//	}

	/*
	 * ===================================================== EXAMPLE 12: EXTRACT
	 * FULL RESPONSE =====================================================
	 * 
	 * Concept:
	 * 
	 * Sometimes we do not want to validate immediately.
	 * 
	 * Instead, we want to store the response in a variable.
	 * 
	 * Why store response?
	 * 
	 * 1. To print response 2. To extract values 3. To perform multiple validations
	 * 4. To pass value to another API 5. To debug the actual response
	 * 
	 * REST Assured Response:
	 * 
	 * Response is a class from REST Assured.
	 * 
	 * It stores: - Status code - Response body - Headers - Cookies - Time
	 * 
	 * Focus:
	 * 
	 * For now, only understand:
	 * 
	 * response.asPrettyString() Prints response body in readable format.
	 * 
	 * response.statusCode() Gives status code.
	 * 
	 */

//	@Test
//	public void example12_extractFullResponse() {
//
//		Response response = given().header("x-api-key", API_KEY)
//
//				.when().get("https://reqres.in/api/users/2");
//
//		System.out.println("Response Body:");
//		System.out.println(response.asPrettyString());
//
//		System.out.println("Status Code:");
//		System.out.println(response.statusCode());
//	}

	/*
	 * ===================================================== EXAMPLE 13: JSONPATH
	 * EXTRACTION =====================================================
	 * 
	 * Concept:
	 * 
	 * JSONPath is used to extract a specific value from JSON response.
	 * 
	 * Example JSON:
	 * 
	 * { "data": { "id": 2, "email": "janet.weaver@reqres.in", "first_name":
	 * "Janet", "last_name": "Weaver" } }
	 * 
	 * To extract id:
	 * 
	 * data.id
	 * 
	 * To extract email:
	 * 
	 * data.email
	 * 
	 * To extract first name:
	 * 
	 * data.first_name
	 * 
	 * Why JSONPath is important:
	 * 
	 * In API testing, we often need to check specific values.
	 * 
	 * Examples:
	 * 
	 * 1. Verify user id 2. Verify email 3. Verify token 4. Verify order id 5.
	 * Verify payment status
	 * 
	 */

//	@Test
//	public void example13_jsonPathExtraction() {
//
//		Response response = given().header("x-api-key", API_KEY)
//
//				.when().get("https://reqres.in/api/users/2");
//
//		int id = response.jsonPath().getInt("data.id");
//		String email = response.jsonPath().getString("data.email");
//		String firstName = response.jsonPath().getString("data.first_name");
//
//		System.out.println("ID: " + id);
//		System.out.println("Email: " + email);
//		System.out.println("First Name: " + firstName);
//	}

	/*
	 * ===================================================== EXAMPLE 14: EXTRACT
	 * LIST FROM RESPONSE =====================================================
	 * 
	 * Concept:
	 * 
	 * Some API responses contain a list or array.
	 * 
	 * Example:
	 * 
	 * { "data": [ { "id": 7, "first_name": "Michael" }, { "id": 8, "first_name":
	 * "Lindsay" } ] }
	 * 
	 * data is an array.
	 * 
	 * To extract all first names:
	 * 
	 * data.first_name
	 * 
	 * This returns a list.
	 * 
	 * Real-world examples:
	 * 
	 * 1. List of employees 2. List of products 3. List of orders 4. List of
	 * students 5. List of transactions
	 * 
	 * Note:
	 * 
	 * This is slightly more advanced than extracting one value, but students should
	 * understand that APIs often return many records.
	 * 
	 */
//
//	@Test
//	public void example14_extractList() {
//
//		Response response = given().header("x-api-key", API_KEY).queryParam("page", 2)
//
//				.when().get("https://reqres.in/api/users");
//
//		List<String> firstNames = response.jsonPath().getList("data.first_name");
//
//		System.out.println("All First Names:");
//		System.out.println(firstNames);
//
//		for (String name : firstNames) {
//			System.out.println(name);
//		}
//	}
//================================
//	

//	// GoRest Base URL
//	String baseURL = "https://gorest.co.in/public/v2";
//
//	// Generate token from gorest.co.in
//	String token = "3596f23b6d21d40943c235dbbc38a6a539898b94ba0a3bd770f900c3a081fccb";
//
//	@Test
//	public void userCRUDChaining() {
//
//		// ============================================================
//		// STEP 1: CREATE USER - POST
//		// ============================================================
//
//		// Email must be unique in GoRest
//		String email = "ashok" + System.currentTimeMillis() + "@example.com";
//
//		String requestBody = "{" + "\"name\":\"Ashok Sharma\"," + "\"email\":\"" + email + "\","
//				+ "\"gender\":\"male\"," + "\"status\":\"active\"" + "}";
//
//		Response createResponse = given().header("Authorization", "Bearer " + token).contentType("application/json")
//				.body(requestBody)
//
//				.when().post(baseURL + "/users")
//
//				.then().statusCode(201).extract().response();
//
//		System.out.println("=================================");
//		System.out.println("USER CREATED");
//		System.out.println("=================================");
//
//		createResponse.prettyPrint();
//
//		// ============================================================
//		// STEP 2: EXTRACT USER ID
//		// ============================================================
//
//		int userId = createResponse.jsonPath().getInt("id");
//
//		System.out.println("Created User ID = " + userId);
//
//		// ============================================================
//		// STEP 3: GET THE SAME USER
//		// ============================================================
//
//		Response getResponse = given().header("Authorization", "Bearer " + token).pathParam("id", userId)
//
//				.when().get(baseURL + "/users/{id}")
//
//				.then().statusCode(200).body("id", equalTo(userId)).body("name", equalTo("Ashok Sharma")).extract()
//				.response();
//
//		System.out.println("=================================");
//		System.out.println("USER DETAILS");
//		System.out.println("=================================");
//
//		getResponse.prettyPrint();
//
//		// ============================================================
//		// STEP 4: UPDATE THE SAME USER - PATCH
//		// ============================================================
//
//		String updateBody = "{" + "\"name\":\"Ashok Kumar Sharma\"," + "\"status\":\"inactive\"" + "}";
//
//		Response updateResponse = given().header("Authorization", "Bearer " + token).contentType("application/json")
//				.pathParam("id", userId).body(updateBody)
//
//				.when().patch(baseURL + "/users/{id}")
//
//				.then().statusCode(200).body("name", equalTo("Ashok Kumar Sharma")).body("status", equalTo("inactive"))
//				.extract().response();
//
//		System.out.println("=================================");
//		System.out.println("USER UPDATED");
//		System.out.println("=================================");
//
//		updateResponse.prettyPrint();
//
//		// ============================================================
//		// STEP 5: DELETE THE SAME USER
//		// ============================================================
//
//		given().header("Authorization", "Bearer " + token).pathParam("id", userId)
//
//				.when().delete(baseURL + "/users/{id}")
//
//				.then().statusCode(204);
//
//		System.out.println("=================================");
//		System.out.println("USER DELETED");
//		System.out.println("User ID = " + userId);
//		System.out.println("=================================");
//
//		// ============================================================
//		// STEP 6: OPTIONAL - VERIFY USER IS DELETED
//		// ============================================================
//
//		given().header("Authorization", "Bearer " + token).pathParam("id", userId)
//
//				.when().get(baseURL + "/users/{id}")
//
//				.then().statusCode(404);
//
//		System.out.println("Deletion verified successfully.");
//	}

	// 1) single file upload

	@Test
	void uploadSingleFile() {
		File myfile = new File("src/test/resources/Test1.txt");

		given().multiPart("file", myfile).contentType("multipart/form-data")

				.when().post("http://localhost:8081/uploadFile").then().statusCode(200)
				.body("fileName", equalTo("Test1.txt")).log().body();

	}

	// 2) Multiple files upload

	// @Test
	void uploadMultipleFiles() {
		File myfile1 = new File("src/test/resources/Test1.txt");
		File myfile2 = new File("src/test/resources/Test2.txt");

		given().multiPart("files", myfile1).multiPart("files", myfile2).contentType("multipart/form-data")

				.when().post("http://localhost:8081/uploadMultipleFiles").then().statusCode(200)
				.body("[0].fileName", equalTo("Test1.txt")).body("[1].fileName", equalTo("Test2.txt")).log().body();

	}

	@Test
	void downloadFile() {
		given().pathParam("filename", "Test1.txt").when().get("http://localhost:8081/downloadFile/{filename}").then()
				.statusCode(200).log().body();

	}

	@Test
	void testCookiesInResponse() {

		Response response = given()

				.when().get("https://www.google.com/").then().log().cookies().statusCode(200)
				// .cookie("AEC","AZ6Zc-XQCdEv0ZJNFHpfDTuM5dGpaRN3fgnnY2gYcn5Zu3tpC7Al7JY3Nw");//
				// cookie value validation - should fail
				.cookie("AEC", notNullValue()).extract().response();

		// Extract a specific cookie
		String cookieValue = response.getCookie("AEC");
		System.out.println("Value of 'AEC' Cookie: " + cookieValue);

		// Extract all the cookies
		Map<String, String> allCookies = response.getCookies();
		System.out.println("All the cookies: " + allCookies);

		// Printing cookies and their values using for loop
		for (String key : allCookies.keySet()) {
			System.out.println(key + ": " + allCookies.get(key));
		}

		// Get detailed information about cookie.
		Cookie cookie_info = response.getDetailedCookie("AEC");

		System.out.println(cookie_info.hasExpiryDate());
		System.out.println(cookie_info.getExpiryDate());
		System.out.println(cookie_info.hasValue());
		System.out.println(cookie_info.getValue());
		System.out.println(cookie_info.isSecured());

	}

}
