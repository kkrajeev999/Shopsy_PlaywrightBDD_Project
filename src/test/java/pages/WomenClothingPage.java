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
        Locator ethnicclothingItems = ethnicWearLocator.locator("a");
        System.out.println("ethnic wear count is " + ethnicclothingItems.count());

         List<String> ethnicactualItems = new ArrayList<>();

         for(int i=0; i<ethnicclothingItems.count(); i++){
             String itemText = ethnicclothingItems.nth(i).innerText();
             ethnicactualItems.add(itemText);
             //System.out.println(itemText);
         }
         return ethnicactualItems;
    }

        public List<String> WomentWesternWearDetails() {
            womenClothingLinkText().hover();
            Locator westernWear = page.locator(Women_WesternWear);
            Locator westernWearList = westernWear.locator("a");
            System.out.println("Western Wear count is " + westernWearList.count());

            List<String> westernactualItems = new ArrayList<>();

            for(int i=0; i<westernWearList.count(); i++){
                String westernEachItemtext = westernWearList.nth(i).innerText();
                westernactualItems.add(westernEachItemtext);

            }

            return westernactualItems;
        }

            public List<String> WomentWinterwearDetails(){
                womenClothingLinkText().hover();
                Locator winterWear = page.locator(Women_WinterWear);
                Locator winterWearList = winterWear.locator("a");
                System.out.println("Winter Wear count is " + winterWearList.count());

                List<String> winterwearActualItems = new ArrayList<>();
                for(int i=0; i<winterWearList.count();i++){
                    String winterWearEachItemtext = winterWearList.nth(i).innerText();
                    winterwearActualItems.add(winterWearEachItemtext);
                }
                return winterwearActualItems;
            }

            public List<String> WomenInnerWearDetails() {

                womenClothingLinkText().hover();
                Locator innerWear = page.locator(Women_InnerWear);
                Locator innerWearList = innerWear.locator("a");
                System.out.println("Inner Wear count is " + innerWearList.count());

                List<String> innerWearActualItems = new ArrayList<>();
                for (int i = 0; i < innerWearList.count(); i++) {
                    String innerWearEachItemsText = innerWearList.nth(i).innerText();
                    innerWearActualItems.add(innerWearEachItemsText);


                }
                    return innerWearActualItems;

            }

            public List<String> WomenLoungeAndActiveWearDetails() {

                womenClothingLinkText().hover();
                Locator loungeAndActiveWear = page.locator(Women_LaungeandActiveWear);
                Locator loungeAndActiveWearList = loungeAndActiveWear.locator("a");
                System.out.println("Lounge and Active Wear count is " + loungeAndActiveWearList.count());

                List<String> loungeAndActiveWearActualItems = new ArrayList<>();
                for (int i = 0; i < loungeAndActiveWearList.count(); i++) {
                    String loungeAndActiveWearEachItemsText = loungeAndActiveWearList.nth(i).innerText();
                    loungeAndActiveWearActualItems.add(loungeAndActiveWearEachItemsText);

                }
                return loungeAndActiveWearActualItems;
            }


    }
