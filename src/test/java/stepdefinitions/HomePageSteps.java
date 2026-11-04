package stepdefinitions;


import base.TestContext;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pages.HomepagePage;

import java.util.Collections;
import java.util.List;

public class HomePageSteps {
        SoftAssert softAssert = new SoftAssert();
        private final TestContext testContext;
        private final HomepagePage homepagePage;
        public HomePageSteps(TestContext testContext) {
            this.testContext = testContext;
           // Page page = testContext.getPage();
            this.homepagePage = new HomepagePage(testContext.getPage());

    }

    @Given("User is on HomePage")
    public void User_is_on_HomePage() {
        testContext.getPage().navigate(testContext.getBaseUrl());
    }


    @When("User check the HomePage features")
    public void User_check_the_HomePage_features(){
    }

    @Then("User click on logo")
    public void User_click_on_logo(){
    boolean islogoenable =  homepagePage.clickLogo();
    Assert.assertTrue(islogoenable, "Logo is enabled");
        System.out.println("click on logo successfully");
        testContext.getPage().waitForTimeout(1000);
    }

    @Then("User check the Logo")
    public void User_check_the_Logo() {
        //homepagePage.LogoText();
        boolean isLogoDisplayed = homepagePage.isLogoDisplayed();
        Assert.assertTrue(isLogoDisplayed, "Logo is not displayed on the homepage.");
        System.out.println("Logo is displayed on the homepage");
        testContext.getPage().waitForTimeout(3000);

    }
    @Then("User check the Text Login")
    public void User_check_the_Text_Login() {
        homepagePage.LoginButtonText();
        homepagePage.LoginButtonIsDisplayed();
        Assert.assertEquals(homepagePage.LoginButtonIsDisplayed().innerText(), "Login", "Login button text does not match.");
        //homepagePage.LoginButtonClick();
        System.out.println("Login button Found successfully.");

    }
    @Then("User check the text Search Box")
    public void User_check_the_text_Search_Box() {
        homepagePage.SearchBoxPlaceholder();
        Assert.assertEquals(homepagePage.SearchBoxPlaceholder(), "Search for Products, Brands and More", "Search box text does not match.");

    }
    @Then("User check the Text Cart")
    public void User_check_the_Text_Cart() {
        homepagePage.CartOption();
        Assert.assertEquals(homepagePage.CartOption(), "Cart", "Cart text does not match.");
    }

    @Then("User check the Text Become a Seller")
    public void User_check_the_Text_Become_a_Seller() {
        homepagePage.BecomeASellerOption();
        Assert.assertEquals(homepagePage.BecomeASellerOption(), "Become a Seller", "Become a Seller text does not match.");
    }
    @Then("User check the footer Text ABOUT Contact Us and Careers")
    public void User_check_the_footer_Text_ABOUT_Contact_Us_and_Careers() {
        List<String> actualTexts = homepagePage.AboutFooterText();
        /*Assert.assertEquals(homepagePage.AboutFooterText().get(0), "Contact Us", "About footer text does not match.");
        Assert.assertEquals(homepagePage.AboutFooterText().get(1), "Careers", "About footer text does not match.");
    */
      /*  Assert.assertEquals(
                homepagePage.AboutFooterText(),
                List.of("Contact Us", "Careers"),
                "About footer text list does not match.");*/
        softAssert.assertEquals(actualTexts.get(0), "Contact Us", "About footer text does not match.");
        softAssert.assertEquals(actualTexts.get(1), "Careers", "About footer text does not match.");
        softAssert.assertAll();
        }



    }


