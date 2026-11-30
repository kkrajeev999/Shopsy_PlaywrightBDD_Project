Feature: Test Women Clothing features


  @SmokeTest
  Scenario: Check the Women Clothing features

    Given User is on Women Clothing Page
    When  User check the Women Clothing features
    Then User check the Women Clothing HeadingText

    Then User check the Women Ethnic Clothing ItemList
    Then User check the Women Western Wear Clothing ItemList
    Then User check the Women Winter Wear Clothing ItemList
    Then User check the Women Inner Wear Clothing ItemList
    Then User check the Women Lounge Wear And Active Wear Clothing ItemList


