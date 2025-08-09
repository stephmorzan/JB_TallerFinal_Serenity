package starter.task;

import io.cucumber.java.ParameterType;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;

public class ItemSteps {

    Response response;
    int idItem;

    @Step
    public void createItem(String nameItem){
        response = RestAssured.given()
                .auth()
                .preemptive()
                .basic("api2025@api2025.com", "12345")
                .body("{" +
                        "\"Content\": \"" + nameItem + "\"" +
                        "}")
                .log().all()
                .when()
                .post("https://todo.ly/api/items.json");
    }

    @Step
    public void verifyResponseCode(int expectedCode){
        response.then().log().all().statusCode(expectedCode);
    }

    @Step
    public void verifyAttributeResponse(String attribute, String expectedValue) {
        response.then().log().all().body(attribute, org.hamcrest.Matchers.equalTo(expectedValue));
    }

    @ParameterType(".*")
    public void getIdItem() {
        idItem = response.then().extract().path("Id");
    }

    @Step
    public void readItem(){
        response = RestAssured.given()
                .auth()
                .preemptive()
                .basic("api2025@api2025.com", "12345")
                .log().all()
                .when()
                .get("https://todo.ly/api/items/" + idItem + ".json");
    }

    @Step
    public void updateItem(String nameItem){
        response = RestAssured.given()
                .auth()
                .preemptive()
                .basic("api2025@api2025.com", "12345")
                .body("{\n" +
                        "  \"Content\":\"" + nameItem + "\n" +
                        "}")
                .log().all()
                .when()
                .put("https://todo.ly/api/items/" + idItem + ".json");
    }

    @Step
    public void deleteItem(){
        response = RestAssured.given()
                .auth()
                .preemptive()
                .basic("api2025@api2025.com", "12345")
                .log().all()
                .when()
                .delete("https://todo.ly/api/items/" + idItem + ".json");
    }
}
