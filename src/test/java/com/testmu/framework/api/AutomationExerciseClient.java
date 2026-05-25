package com.testmu.framework.api;

import com.testmu.framework.config.Config;
import com.testmu.framework.model.RegistrationPayload;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class AutomationExerciseClient {
  private final RequestSpecification spec;

  public AutomationExerciseClient() {
    this.spec =
        RestAssured.given().relaxedHTTPSValidation().baseUri(Config.apiBaseUrl()).accept(ContentType.JSON);
  }

  public Response getProductsList() {
    return spec.when().get("/api/productsList");
  }

  public Response postProductsList() {
    return spec.contentType(ContentType.URLENC).when().post("/api/productsList");
  }

  public Response verifyLogin(String email, String password) {
    return spec.contentType(ContentType.URLENC)
        .formParam("email", email)
        .formParam("password", password)
        .when()
        .post("/api/verifyLogin");
  }

  public Response searchProductMissingParam() {
    return spec.contentType(ContentType.URLENC).when().post("/api/searchProduct");
  }

  public Response searchProduct(String searchProduct) {
    return spec.contentType(ContentType.URLENC)
        .formParam("search_product", searchProduct)
        .when()
        .post("/api/searchProduct");
  }

  public Response createAccount(RegistrationPayload p) {
    return spec.contentType(ContentType.URLENC)
        .formParam("name", p.name())
        .formParam("email", p.email())
        .formParam("password", p.password())
        .formParam("title", p.title())
        .formParam("birth_date", p.birth_date())
        .formParam("birth_month", p.birth_month())
        .formParam("birth_year", p.birth_year())
        .formParam("firstname", p.firstname())
        .formParam("lastname", p.lastname())
        .formParam("company", p.company())
        .formParam("address1", p.address1())
        .formParam("address2", p.address2())
        .formParam("country", p.country())
        .formParam("zipcode", p.zipcode())
        .formParam("state", p.state())
        .formParam("city", p.city())
        .formParam("mobile_number", p.mobile_number())
        .when()
        .post("/api/createAccount");
  }

  public Response updateAccount(RegistrationPayload p) {
    return spec.contentType(ContentType.URLENC)
        .formParam("name", p.name())
        .formParam("email", p.email())
        .formParam("password", p.password())
        .formParam("title", p.title())
        .formParam("birth_date", p.birth_date())
        .formParam("birth_month", p.birth_month())
        .formParam("birth_year", p.birth_year())
        .formParam("firstname", p.firstname())
        .formParam("lastname", p.lastname())
        .formParam("company", p.company())
        .formParam("address1", p.address1())
        .formParam("address2", p.address2())
        .formParam("country", p.country())
        .formParam("zipcode", p.zipcode())
        .formParam("state", p.state())
        .formParam("city", p.city())
        .formParam("mobile_number", p.mobile_number())
        .when()
        .put("/api/updateAccount");
  }

  public Response deleteAccount(String email, String password) {
    return spec.contentType(ContentType.URLENC)
        .formParam("email", email)
        .formParam("password", password)
        .when()
        .delete("/api/deleteAccount");
  }

  public Response getUserDetailByEmail(String email) {
    String q = URLEncoder.encode(email, StandardCharsets.UTF_8);
    return spec.when().get("/api/getUserDetailByEmail?email=" + q);
  }
}
