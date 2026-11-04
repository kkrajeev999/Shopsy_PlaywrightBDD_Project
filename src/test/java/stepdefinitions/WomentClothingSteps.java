package stepdefinitions;


import base.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.WomenClothingPage;

import java.util.List;

public class WomentClothingSteps {
           private final TestContext testContext;
           private final WomenClothingPage womentClothingPage;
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
    @Then("User check the Women Clothing ItemList")
    public void User_check_the_Women_Clothing_ItemList() {
        System.out.println("User check the Women Clothing ItemList");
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
                "Jeggings"
                /*"Western Wear"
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
                "Dresses",
                "Winter Wear",
                "Jackets",
                "Ponchos",
                "Sweaters",
                "Shrugs",
                "Sweatshirts",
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

                Assert.assertEquals(actualWomentEthnicWearDetails , expectedWomentClothingItems , "Not matching the list");

    }
}

