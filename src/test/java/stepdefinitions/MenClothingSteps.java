package stepdefinitions;


import base.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pages.WomenClothingPage;

import java.util.List;

public class WomentClothingSteps {


           private final TestContext testContext;
           private final WomenClothingPage womentClothingPage;
           SoftAssert softAssert = new SoftAssert();

           public WomentClothingSteps(TestContext testContext) {
               this.testContext = testContext;
               this.womentClothingPage = new WomenClothingPage(testContext.getPage());
           }

    @Given("User is on Women Clothing Page")
    public void user_is_on_women_clothing_page()
    {
        testContext.getPage().navigate(testContext.getBaseUrl());
        System.out.println("User is on Women Clothing Page");

    }

    @When("User check the Women Clothing features")
    public void user_check_the_women_clothing_page_features() {
        System.out.println("User check the Women Clothing Page features");
    };
    @Then("User check the Women Clothing HeadingText")
    public void User_check_the_Women_Clothing_HeadingText() {
        System.out.println("User check the Women Clothing HeadingText");
        womentClothingPage.womenClothingLinkText();
        Assert.assertEquals(womentClothingPage.womenClothingLinkText().textContent(), "Women Clothing" , "Women's Clothing Heading Text does not match.");

}
    @Then("User check the Women Ethnic Clothing ItemList")
    public void User_check_the_Women_Ethnic_Clothing_ItemList() {
        System.out.println("User check the Women Ethnic Clothing ItemList");
        womentClothingPage.WomenEthinicWearDetails();

        List<String> expectedWomentClothingItems = List.of(
                "Sarees",
                "Lehenga Cholis",
                "Blouses",
                "Dupattas",
                "Patiala Salwar",
                "Kurtas",
                "Sharara Pants",
                "Ethnic Sets",
                "Petticoats",
                "Leggings",
                "Dhoti",
                "Jeggingsa"
                /*
                ,
                "Innerwear",
                "Bras",
                "Camisoles",
                "Lingerie Sets",
                "Shapewear",
                "Thermals",
                "Panties",
                "Tights",
                "All Innerwear",
                "Loungewear & Activewear",
                "Nightdress",
                "Swimsuits",
                "Tracksuits",
                "Night Suits",
                "Bathrobes"*/
        );
                List<String> actualWomentEthnicWearDetails = womentClothingPage.WomenEthinicWearDetails();

                //Assert.assertEquals(actualWomentEthnicWearDetails , expectedWomentClothingItems , "Ethnic Wear Items are not matching the list");
        testContext.getSoftAssert().assertEquals(actualWomentEthnicWearDetails , expectedWomentClothingItems , "Ethnic Wear Items are not matching the list");


    }
            @Then("User check the Women Western Wear Clothing ItemList")
            public void User_check_the_Women_Western_Clothing_ItemList() {
                //System.out.println("User check the Women Western Clothing ItemList");

                    womentClothingPage.WomentWesternWearDetails();
                    List<String> expectedWomentWesterwearItems = List.of(
                            "Skirts",
                            "Waistcoats",
                            "T-Shirts",
                            "Shirts",
                            "Jeans",
                            "Shorts",
                            "Top",
                            "Trousers",
                            "Jumpsuits",
                            "Gowns",
                            "Dungarees",
                            "Dressesa"
                    );

                    List<String> actualWomentWesternWearDetails = womentClothingPage.WomentWesternWearDetails();
                    //Assert.assertEquals(actualWomentWesternWearDetails , expectedWomentWesterwearItems , "Western Items Wear Not matching the list");
                testContext.getSoftAssert().assertEquals(actualWomentWesternWearDetails , expectedWomentWesterwearItems , "Western Items Wear Not matching the list");

    }


            @Then("User check the Women Winter Wear Clothing ItemList")
            public void User_check_the_Women_Western_Wear_Clothing_ItemList(){

                womentClothingPage.WomentWinterwearDetails();
                List<String> expectedWomentWinterwearItems = List.of(
                        "Jackets",
                        "Ponchos",
                        "Sweaters",
                        "Shrugs"
                        ,"Sweatshirtsa"
                );

                List<String> actualWomentWinterWearDetails = womentClothingPage.WomentWinterwearDetails();
                //Assert.assertEquals(actualWomentWinterWearDetails , expectedWomentWinterwearItems , "Winter Wear ItemsNot matching the list");
                testContext.getSoftAssert().assertEquals(actualWomentWinterWearDetails , expectedWomentWinterwearItems , "Winter Wear ItemsNot matching the list");


    }
            @Then("User check the Women Inner Wear Clothing ItemList")
            public void User_check_the_Women_Inner_Wear_Clothing_ItemList(){
                womentClothingPage.WomenInnerWearDetails();
                List<String> expectedWomentInnerwearItems = List.of(
                        "Bras",
                        "Camisoles",
                        "Lingerie Sets",
                        "Shapewear",
                        "Thermals",
                        "Panties",
                        "Tights"
                        ,"All Innerweara"
                );

                List<String> actualWomentInnerWearDetails = womentClothingPage.WomenInnerWearDetails();
                //Assert.assertEquals(actualWomentInnerWearDetails , expectedWomentInnerwearItems , "Inner Wear Items Not matching the list");
                testContext.getSoftAssert().assertEquals(actualWomentInnerWearDetails , expectedWomentInnerwearItems , "Inner Wear Items Not matching the list");

            }

            @Then("User check the Women Lounge Wear And Active Wear Clothing ItemList")
            public void User_check_the_Women_Lounge_Wear_And_Active_Wear_Clothing_ItemList(){
                womentClothingPage.WomenLoungeAndActiveWearDetails();
                List<String> expectedWomentLoungeAndActivewearItems = List.of(
                        "Nightdress",
                        "Swimsuits",
                        "Tracksuits",
                        "Night Suits"
                        ,"Bathrobesa"
                );

                List<String> actualWomentLoungeAndActiveWearDetails = womentClothingPage.WomenLoungeAndActiveWearDetails();
                //Assert.assertEquals(actualWomentLoungeAndActiveWearDetails , expectedWomentLoungeAndActivewearItems , "Lounge and Active Wear Not matching the list");
                testContext.getSoftAssert().assertEquals(actualWomentLoungeAndActiveWearDetails , expectedWomentLoungeAndActivewearItems , "Lounge and Active Wear Not matching the list");

    }
}

