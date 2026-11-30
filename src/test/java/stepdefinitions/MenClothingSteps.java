package stepdefinitions;


import base.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pages.MenClothingPage;
import pages.WomenClothingPage;

import java.util.List;

public class MenClothingSteps {


           private final TestContext testContext;
           private final MenClothingPage menClothingPage;
           SoftAssert softAssert = new SoftAssert();

           public MenClothingSteps(TestContext testContext) {
               this.testContext = testContext;
               this.menClothingPage = new MenClothingPage(testContext.getPage());
           }

    @Given("User is on Men Clothing Page")
    public void User_is_on_Men_Clothing_Page()
    {
        testContext.getPage().navigate(testContext.getBaseUrl());
        System.out.println("User is on Men Clothing Page");

    }

    @When("User check the Men Clothing features")
    public void User_check_the_Men_Clothing_features() {
        System.out.println("User check the Women Clothing Page features");
    };

    @Then("User check the Men Clothing HeadingText")
    public void User_check_the_Men_Clothing_HeadingText() {
        System.out.println("User check the Women Clothing HeadingText");
        menClothingPage.menClothingLinkText();
        Assert.assertEquals(menClothingPage.menClothingLinkText().textContent(), "Men Clothing" , "Men's Clothing Heading Text does not match.");

}
    @Then("User check the Men Ethnic Clothing ItemList")
    public void User_check_the_Men_Ethnic_Clothing_ItemList() {
        System.out.println("User check the Men Ethnic Clothing ItemList");
        menClothingPage.MenEthinicWearDetails();

        List<String> expectedMenClothingItems = List.of(
                "Sherwani",
                "Dhotis",
                "Kurtas",
                "Harem Pants",
                "Ethnic Bottom",
                "All Ethnic Wear"
        );
                List<String> actualWomentEthnicWearDetails = menClothingPage.MenEthinicWearDetails();

                //Assert.assertEquals(actualWomentEthnicWearDetails , expectedWomentClothingItems , "Ethnic Wear Items are not matching the list");
        testContext.getSoftAssert().assertEquals(actualWomentEthnicWearDetails , expectedMenClothingItems , "Ethnic Wear Items are not matching the list");


    }
            @Then("User check the Men Western Wear Clothing ItemList")
            public void User_check_the_Men_Western_Wear_Clothing_ItemList() {
                //System.out.println("User check the Women Western Clothing ItemList");

                    menClothingPage.menWesternWearDetails();
                    List<String> expectedMenWesternWearItems = List.of(
                            "Jeansa",
                            "T-Shirts",
                            "Jackets",
                            "Sweatshirts",
                            "Shrugs",
                            "Shorts",
                            "Cargo Pants",
                            "Co-ord Sets",
                            "Topwear",
                            "Sweaters"
                    );

                    List<String> actualMenWesternWearDetails = menClothingPage.menWesternWearDetails();
                    //Assert.assertEquals(actualWomentWesternWearDetails , expectedWomentWesterwearItems , "Western Items Wear Not matching the list");
                testContext.getSoftAssert().assertEquals(actualMenWesternWearDetails , expectedMenWesternWearItems , "Western Items Wear Not matching the list");

    }


            @Then("User check the Men Formal Wear Clothing ItemList")
            public void User_check_the_Men_Formal_Wear_Clothing_ItemList(){

                menClothingPage.MenFormalWearDetails();
                List<String> expectedMenFormalwearItems = List.of(
                        "Shirtsa",
                        "Blazers",
                        "Waistcoats",
                        "Trousers",
                        "Suits",
                        "Formal Shirts"
                );

                List<String> actualmenWinterWearDetails = menClothingPage.MenFormalWearDetails();
                //Assert.assertEquals(actualWomentWinterWearDetails , expectedWomentWinterwearItems , "Winter Wear ItemsNot matching the list");
                testContext.getSoftAssert().assertEquals(actualmenWinterWearDetails , expectedMenFormalwearItems , "Winter Wear ItemsNot matching the list");


    }
            @Then("User check the Men Inner Wear Clothing ItemList")
            public void User_check_the_Men_Inner_Wear_Clothing_ItemList(){
                menClothingPage.MenInnerWearDetails();
                List<String> expectedMenInnerwearItems = List.of(
                        "Vests",
                        "Underwear",
                        "Lungis",
                        "Night Suits",
                        "Bandana",
                        "Thermals",
                        "Innerwear",
                        "Boxers",
                        "Tights",
                        "Bodyshaper"
                );

                List<String> actualMenInnerWearDetails = menClothingPage.MenInnerWearDetails();
                //Assert.assertEquals(actualMenInnerWearDetails , expectedMenInnerwearItems , "Inner Wear Items Not matching the list");
                testContext.getSoftAssert().assertEquals(actualMenInnerWearDetails , expectedMenInnerwearItems , "Inner Wear Items Not matching the list");

            }

            @Then("User check the Men Lounge Wear Active and more Clothing ItemList")
            public void User_check_the_Men_Lounge_Wear_And_Active_Wear_Clothing_ItemList(){
                menClothingPage.MenLoungeAndActiveWearDetails();
                List<String> expectedMenLoungeAndActivewearItems = List.of(
                        "Track Pant",
                        "Tracksuits",
                        "Swimming Costume",
                        "Bathrobes",
                        "Winter Wear",
                        "Gloves"
                );

                List<String> actualMenLoungeAndActiveWearDetails = menClothingPage.MenLoungeAndActiveWearDetails();
                //Assert.assertEquals(actualWomentLoungeAndActiveWearDetails , expectedWomentLoungeAndActivewearItems , "Lounge and Active Wear Not matching the list");
                testContext.getSoftAssert().assertEquals(actualMenLoungeAndActiveWearDetails , expectedMenLoungeAndActivewearItems , "Lounge and Active Wear Not matching the list");

    }
}

