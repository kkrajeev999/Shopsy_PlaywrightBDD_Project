package pages;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.List;


public class MenClothingPage {
    Page page;
    private String Men_Clothing_heading_Locator = "a[href='/mens-clothing-online']";
    private String Men_EthnicWear = "(//div[@class=\"css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by\"])[1]";
    private String Men_WesternWear = "(//div[@class=\"css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by\"])[2]";
    private String Men_formerWear = "(//div[@class=\"css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by\"])[3]";
    private String Men_InnerWear = "(//div[@class=\"css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by\"])[4]";
    private String Men_LaungeandActiveWear = "(//div[@class=\"css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by\"])[5]";


    private Locator MenClothingLink;
    public MenClothingPage(Page page) {
        this.page = page;
    }

    public Locator menClothingLinkText() {
        MenClothingLink = page.locator(Men_Clothing_heading_Locator);
        String menClothingLinktext = MenClothingLink.textContent();
        System.out.println("Women Clothing heading link: " + menClothingLinktext);
        return MenClothingLink;

    }


    public List<String> MenEthinicWearDetails() {
        menClothingLinkText().hover();

        Locator ethnicWearLocator = page.locator(Men_EthnicWear);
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

        public List<String> menWesternWearDetails() {
            menClothingLinkText().hover();
            Locator westernWear = page.locator(Men_WesternWear);
            Locator westernWearList = westernWear.locator("a");
            System.out.println("Western Wear count is " + westernWearList.count());

            List<String> westernactualItems = new ArrayList<>();

            for(int i=0; i<westernWearList.count(); i++){
                String westernEachItemtext = westernWearList.nth(i).innerText();
                westernactualItems.add(westernEachItemtext);

            }

            return westernactualItems;
        }

            public List<String> MenFormalWearDetails(){
                menClothingLinkText().hover();
                Locator winterWear = page.locator(Men_formerWear);
                Locator winterWearList = winterWear.locator("a");
                System.out.println("Winter Wear count is " + winterWearList.count());

                List<String> winterwearActualItems = new ArrayList<>();
                for(int i=0; i<winterWearList.count();i++){
                    String winterWearEachItemtext = winterWearList.nth(i).innerText();
                    winterwearActualItems.add(winterWearEachItemtext);
                }
                return winterwearActualItems;
            }

            public List<String> MenInnerWearDetails() {

                menClothingLinkText().hover();
                Locator innerWear = page.locator(Men_InnerWear);
                Locator innerWearList = innerWear.locator("a");
                System.out.println("Inner Wear count is " + innerWearList.count());

                List<String> innerWearActualItems = new ArrayList<>();
                for (int i = 0; i < innerWearList.count(); i++) {
                    String innerWearEachItemsText = innerWearList.nth(i).innerText();
                    innerWearActualItems.add(innerWearEachItemsText);


                }
                    return innerWearActualItems;

            }

            public List<String> MenLoungeAndActiveWearDetails() {

                menClothingLinkText().hover();
                Locator loungeAndActiveWear = page.locator(Men_LaungeandActiveWear);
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
