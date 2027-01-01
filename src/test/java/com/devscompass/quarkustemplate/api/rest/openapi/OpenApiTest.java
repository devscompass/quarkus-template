package com.devscompass.quarkustemplate.api.rest.openapi;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.hasKey;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.ws.rs.core.MediaType;
import org.junit.jupiter.api.Test;

@QuarkusTest
class OpenApiTest {

  @Test
  void testOpenApiJsonSpec() {
    given()
        .basePath("")
        .accept(MediaType.APPLICATION_JSON)
        .when()
        .get("/q/openapi")
        .then()
        .statusCode(200)
        .contentType(containsString(MediaType.APPLICATION_JSON))
        .body("info.title", is("Quarkus Template"))
        .body("paths.'/api/ping'", hasKey("get"))
        .body("paths.'/api/v1/note'", hasKey("get"))
        .body("paths.'/api/v1/note'", hasKey("post"))
        .body("paths.'/api/v1/note/{id}'", hasKey("get"))
        .body("paths.'/api/v1/note/{id}'", hasKey("patch"))
        .body("paths.'/api/v1/note/{id}'", hasKey("delete"))
        .body("components.schemas", hasKey("NoteDTO"))
        .body("components.schemas", hasKey("NoteSummaryDTO"))
        .body("components.schemas", hasKey("NoteCreateDTO"))
        .body("components.schemas", hasKey("NoteUpdateDTO"));
  }

  @Test
  void testOpenApiYamlSpec() {
    given()
        .basePath("")
        .when()
        .get("/q/openapi")
        .then()
        .statusCode(200)
        .body(containsString("openapi:"))
        .body(containsString("Quarkus Template"));
  }

  @Test
  void testSwaggerUiEndpoint() {
    given()
        .basePath("")
        .when()
        .get("/q/swagger/")
        .then()
        .statusCode(200)
        .contentType(containsString(MediaType.TEXT_HTML))
        .body(containsString("swagger-ui"));
  }
}
