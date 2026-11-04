package pages;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.List;


public class WomenClothingPage {
    Page page;
    private String Women_Clothing_heading_Locator = "a[href=\"/womens-clothing-online\"]";
    private String Women_EthnicWear = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[1]";
    private String Women_WesternWear = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[2]";
    private String Women_WinterWear = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[3]";
    private String Women_InnerWear = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[4]";
    private String Women_LaungeandActiveWear = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[5]";


    private Locator WomenClothingLink;

    public WomenClothingPage(Page page) {
        this.page = page;
    }

    public Locator womenClothingLinkText() {
        WomenClothingLink = page.locator(Women_Clothing_heading_Locator);
        String WomenClothingLinktext = WomenClothingLink.textContent();
        System.out.println("Women Clothing heading link: " + WomenClothingLinktext);
        return WomenClothingLink;

    }


    public List<String> WomenEthinicWearDetails() {
        womenClothingLinkText().hover();

        Locator ethnicWearLocator = page.locator(Women_EthnicWear);
        Locator clothingItems = ethnicWearLocator.locator("a");
        System.out.println(clothingItems.count());

         List<String> actualItems = new ArrayList<>();

         for(int i=0; i<clothingItems.count(); i++){
             String itemText = clothingItems.nth(i).innerText();
             actualItems.add(itemText);
             //System.out.println(itemText);
         }
         return actualItems;
    }
    }
