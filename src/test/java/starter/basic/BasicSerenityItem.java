package starter.basic;

import net.serenitybdd.annotations.Steps;
import org.junit.jupiter.api.Test;
import starter.task.ItemSteps;

public class BasicSerenityItem {

    @Steps
    ItemSteps itemSteps = new ItemSteps();

    @Test
    public void createProjectUsingScreenPlay(){
        itemSteps.createItem("Serenity_Item");
        itemSteps.verifyResponseCode(200);
        itemSteps.verifyAttributeResponse("Content", "Serenity_Item");
        itemSteps.getIdItem();
        itemSteps.readItem();
        itemSteps.updateItem("Serenity_Item_Update");
        itemSteps.deleteItem();
    }
}
