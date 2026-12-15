package pages;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.List;


public class KidsClothingPage {
    Page page;
    private String Kids_Clothing_heading_Locator = "a[href='/kids-clothing-online']";
    private String Kids_Girls_Wear = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[1]";
    private String Kids_Girls_Ethnic_Wear = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[2]";
    private String Kids_Boys_Wear = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[3]";
    private String Kids_Wester_Wear = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[4]";
    private String Kids_nnerwear_Activewear_more = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[5]";
    private String Kids_Ethnic_Wear = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[6]";
    private String Kids_Winter_Wear = "(//div[@class='css-175oi2r r-1habvwh r-18u37iz r-1d7fvdj r-1mi0q7o r-m611by'])[7]";

    private Locator KidsClothingLink;
    public KidsClothingPage(Page page) {
        this.page = page;
    }

    public Locator kidsClothingLinkText() {
        KidsClothingLink = page.locator(Kids_Clothing_heading_Locator).nth(0);
        String WomenClothingLinktext = KidsClothingLink.innerText();
        System.out.println("Women Clothing heading link: " + WomenClothingLinktext);
        return KidsClothingLink;

    }


    //Kids_Girls_Wear
    public List<String> KidsGirlsWearDetails() {
        kidsClothingLinkText().hover();

        Locator kids_Girls_Wear = page.locator(Kids_Girls_Wear);
        Locator kidsGirlswearItems = kids_Girls_Wear.locator("a");
        System.out.println("kids Girls wear count is " + kidsGirlswearItems.count());

         List<String> kidsGirlswearItemsList = new ArrayList<>();

         for(int i=0; i<kidsGirlswearItems.count(); i++){
             String itemText = kidsGirlswearItems.nth(i).innerText();
             kidsGirlswearItemsList.add(itemText);
             //System.out.println(itemText);
         }
         return kidsGirlswearItemsList;
    }


    //Kids_Girls_Ethnic_Wear
    public List<String> KidsGirlsEthnicWearDetails() {
        kidsClothingLinkText().hover();

        Locator kids_Girls_Ethnic_Wear = page.locator(Kids_Girls_Ethnic_Wear);
        Locator kidsGirlswearItems = kids_Girls_Ethnic_Wear.locator("a");
        System.out.println("kids Girls ethnic wear count is " + kidsGirlswearItems.count());

        List<String> kidsGirlswearItemsList = new ArrayList<>();

        for(int i=0; i<kidsGirlswearItems.count(); i++){
            String itemText = kidsGirlswearItems.nth(i).innerText();
            kidsGirlswearItemsList.add(itemText);
            //System.out.println(itemText);
        }
        return kidsGirlswearItemsList;
    }

     //Kids_Boys_Wear
        public List<String> KidsBoysWearDetails() {
            kidsClothingLinkText().hover();
            Locator boysWear = page.locator(Kids_Boys_Wear);
            Locator boysWearList = boysWear.locator("a");
            System.out.println("Boys Wear count is " + boysWearList.count());

            List<String> boysactualItems = new ArrayList<>();

            for (int i = 0; i < boysWearList.count(); i++) {
                String boysEachItemtext = boysWearList.nth(i).innerText();
                boysactualItems.add(boysEachItemtext);
            }

            return boysactualItems;
        }

            //Kids_Wester_Wear
            public List<String> KidsWesterWearDetails(){
                kidsClothingLinkText().hover();
                Locator winterWear = page.locator(Kids_Wester_Wear);
                Locator winterWearList = winterWear.locator("a");
                System.out.println("Winter Wear count is " + winterWearList.count());

                List<String> winterwearActualItems = new ArrayList<>();
                for(int i=0; i<winterWearList.count();i++){
                    String winterWearEachItemtext = winterWearList.nth(i).innerText();
                    winterwearActualItems.add(winterWearEachItemtext);
                }
                return winterwearActualItems;
            }
    }
