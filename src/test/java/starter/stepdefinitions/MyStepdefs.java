package starter.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Delete;
import net.serenitybdd.screenplay.rest.interactions.Get;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.serenitybdd.screenplay.rest.interactions.Put;

public class MyStepdefs {

    String user = "api2025@api2025.com";
    String pwd = "12345";
    int idItem;

    @Given("{actor} is an user in todo.ly")
    public void adminIsAnUserInTodoLy(Actor actor) {
        actor.whoCan(CallAnApi.at("https://todo.ly/api/"));
    }

    @When("{actor} creates a new item: {string}")
    public void heCreatesANewItem(Actor actor, String item) {
        actor.attemptsTo(
                Post.to("items.json")
                        .with(
                                requestSpecification ->  requestSpecification.given()
                                        .auth()
                                        .preemptive()
                                        .basic(user,pwd)
                                        .body("{" +
                                                "\"Content\":\""+item+"\"" +
                                                "}")
                                        .log().all()
                        )
        );
    }

    @And("{actor} verifies the item created: {string}")
    public void heVerifiesTheItemCreated(Actor actor, String expected) {
        SerenityRest.lastResponse().then().log().all().body("Content", org.hamcrest.Matchers.equalTo(expected));
    }

    @ParameterType(".*")
    public Actor actor(String name){
        return OnStage.theActorCalled(name);
    }

    @ParameterType(".*")
    public int getIdItem(){
        return SerenityRest.lastResponse().then().extract().path("Id");
    }

    @Before
    public void hook(){
        OnStage.setTheStage(new OnlineCast());
    }

    @When("{actor} reads a new item: {string}")
    public void heReadsANewItem(Actor actor, String item) {
        idItem = getIdItem();
        actor.attemptsTo(
                Get.resource("items/" + idItem + ".json")
                        .with(
                                requestSpecification ->  requestSpecification.given()
                                        .auth()
                                        .preemptive()
                                        .basic(user,pwd)
                                        .log().all()
                        )
        );
    }

    @When("{actor} updates an item: {string}")
    public void heUpdatesAnItem(Actor actor, String item) {
        actor.attemptsTo(
                Put.to("items/" + idItem + ".json")
                        .with(
                                requestSpecification ->  requestSpecification.given()
                                        .auth()
                                        .preemptive()
                                        .basic(user,pwd)
                                        .body("{\n" +
                                                "  \"Content\":\""+item+"\"\n" +
                                                "}")
                                        .log().all()
                        )
        );
    }

    @When("{actor} deletes the item: {string}")
    public void heDeletesTheItem(Actor actor, String item) {
        actor.attemptsTo(
                Delete.from("items/" + idItem + ".json")
                        .with(
                                requestSpecification ->  requestSpecification.given()
                                        .auth()
                                        .preemptive()
                                        .basic(user,pwd)
                                        .log().all()
                        )
        );
    }
}
