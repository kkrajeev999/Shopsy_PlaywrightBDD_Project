package stepdefinitions;


import base.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pages.KidsClothingPage;
import pages.WomenClothingPage;

import java.util.List;

public class KidsClothingSteps {


           private final TestContext testContext;
           private final KidsClothingPage kidsClothingPage;
           SoftAssert softAssert = new SoftAssert();

           public KidsClothingSteps(TestContext testContext) {
               this.testContext = testContext;
               this.kidsClothingPage = new KidsClothingPage(testContext.getPage());
           }

    @Given("User is on Kids Clothing Page")
    public void user_is_on_kids_clothing_page()
    {
        testContext.getPage().navigate(testContext.getBaseUrl());
        System.out.println("User is on Kids Clothing Page");

    }

    @When("User check the Kids Clothing features")
    public void user_check_the_kids_clothing_page_features() {
        System.out.println("User check the Kids Clothing Page features");
    };

    @Then("User check the Kids Clothing HeadingText")
    public void User_check_the_Kids_Clothing_HeadingText() {
        System.out.println("User check the Kids Clothing HeadingText");
        kidsClothingPage.kidsClothingLinkText();
        Assert.assertEquals(kidsClothingPage.kidsClothingLinkText().textContent(), "Kids Clothing" , "Kids's Clothing Heading Text does not match.");

    }


    @Then("User check the Kids Girls Wear Clothing ItemList")
    public void User_check_the_Kids_Girls_Wear_Clothing_ItemList() {
        System.out.println("User check the Kids Girls Wear Clothing ItemList");
        kidsClothingPage.KidsGirlsWearDetails();

        List<String> expectedKidsGirlsWearItems = List.of(
                "Cargo Pants",
                "Frocks",
                "Tops",
                "Dresses",
                "Jeans",
                "Jumpsuits",
                "Shorts",
                "Skirts",
                "Swimsuits",
                "Trackpants",
                "Underwear",
                "Night Suits"
        );

                List<String> actualKidsGirlsWearDetails = kidsClothingPage.KidsGirlsWearDetails();

                //Assert.assertEquals(actualWomentEthnicWearDetails , expectedWomentClothingItems , "Ethnic Wear Items are not matching the list");
        testContext.getSoftAssert().assertEquals(actualKidsGirlsWearDetails , expectedKidsGirlsWearItems , "Ethnic Wear Items are not matching the list");


    }

/*

            @Then("User check the Women Winter Wear Clothing ItemList")
            public void User_check_the_Women_Western_Wear_Clothing_ItemList(){

                womentClothingPage.WomentWinterwearDetails();
                List<String> expectedWomentWinterwearItems = List.of(
                        "Jackets",
                        "Ponchos",
                        "Sweaters",
                        "Shrugs"
                        ,"Sweatshirts"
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
                        ,"All Innerwear"
                );

                List<String> actualWomentInnerWearDetails = womentClothingPage.WomenInnerWearDetails();
                //Assert.assertEquals(actualWomentInnerWearDetails , expectedWomentInnerwearItems , "Inner Wear Items Not matching the list");
                testContext.getSoftAssert().assertEquals(actualWomentInnerWearDetails , expectedWomentInnerwearItems , "Inner Wear Items Not matching the list");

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
                "Dresses"
        );

        List<String> actualWomentWesternWearDetails = womentClothingPage.WomentWesternWearDetails();
        //Assert.assertEquals(actualWomentWesternWearDetails , expectedWomentWesterwearItems , "Western Items Wear Not matching the list");
        testContext.getSoftAssert().assertEquals(actualWomentWesternWearDetails , expectedWomentWesterwearItems , "Western Items Wear Not matching the list");

    }

            @Then("User check the Women Lounge Wear And Active Wear Clothing ItemList")
            public void User_check_the_Women_Lounge_Wear_And_Active_Wear_Clothing_ItemList(){
                womentClothingPage.WomenLoungeAndActiveWearDetails();
                List<String> expectedWomentLoungeAndActivewearItems = List.of(
                        "Nightdress",
                        "Swimsuits",
                        "Tracksuits",
                        "Night Suits"
                        ,"Bathrobes"
                );

                List<String> actualWomentLoungeAndActiveWearDetails = womentClothingPage.WomenLoungeAndActiveWearDetails();
                //Assert.assertEquals(actualWomentLoungeAndActiveWearDetails , expectedWomentLoungeAndActivewearItems , "Lounge and Active Wear Not matching the list");
                testContext.getSoftAssert().assertEquals(actualWomentLoungeAndActiveWearDetails , expectedWomentLoungeAndActivewearItems , "Lounge and Active Wear Not matching the list");

    }
*/
}

