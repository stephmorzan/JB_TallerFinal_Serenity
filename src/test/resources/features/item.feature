Feature: Project
  Scenario: Create Project

    Given User1 is an user in todo.ly
    When he creates a new item: "Serenity_Item"
    And he verifies the item created: "Serenity_Item"

    Given User1 is an user in todo.ly
    When he reads a new item: "Serenity_Item"
    And he verifies the item created: "Serenity_Item"

    Given User1 is an user in todo.ly
    When he updates an item: "Serenity_Item_Update"
    And he verifies the item created: "Serenity_Item_Update"

    Given User1 is an user in todo.ly
    When he deletes the item: "Serenity_Item_Update"
    And he verifies the item created: "Serenity_Item_Update"