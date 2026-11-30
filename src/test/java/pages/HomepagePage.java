package pages;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;


public class HomepagePage {
    Page page;
    private String homepagelogo = "//a[@aria-label='Go Home']";
    private String loginbutton = "Login";
    private String searchboxplaceholder = "Search for Products, Brands and More";
    private String cart = "//div[@class='sc-c7361652-1 kDIjRO' and normalize-space()='Cart']";
    private String becomeaSeller = "//div[@class='sc-c7361652-1 kDIjRO' and normalize-space()='Become a Seller']";
    private String aboutfooterContactus = "a[aria-label='Contact Us']";
    private String aboutfooterCareer = "a[aria-label='Careers']";

    public HomepagePage(Page page) {
        this.page = page;
    }

    public boolean clickLogo() {
        Locator logoLocator = page.locator(homepagelogo);
        System.out.println("The Title of the Page is " +page.title());
        //String logotext = logoLocator.textContent();
       //System.out.println("Logo Text: " + logotext);
        logoLocator.isEnabled();
        logoLocator.click();

        return logoLocator.isEnabled();
    }
       /* public void LogoText()  {
        Locator logoLocator =  page.locator(homepagelogoone);
        String logoText = logoLocator.textContent();
        System.out.println("Logo Text: " + logoText);
        }*/

    public boolean isLogoDisplayed() {

        page.waitForTimeout(1000);
        Locator locatorlogo = page.locator(homepagelogo);
        System.out.println("current URL " + page.url());
        System.out.println("Locator count " + locatorlogo.count());
        return locatorlogo.isVisible();
    }


    public void LoginButtonText() {
        Locator loginbuttonLocator = page.getByText(loginbutton);
        String logintext = loginbuttonLocator.innerText();
        System.out.println("Login Button Text: " + logintext);
    }

    public Locator LoginButtonIsDisplayed() {
        Locator loginbuttonLocator = page.getByText(loginbutton);
        loginbuttonLocator.isVisible();
        return loginbuttonLocator;
    }

    public Locator LoginButtonClick() {
        Locator loginbuttonLocator = page.getByText(loginbutton);
        loginbuttonLocator.click();
        return loginbuttonLocator;
    }

    public String SearchBoxPlaceholder() {
        Locator searchboxLocator = page.getByPlaceholder(searchboxplaceholder);
        String placeholderText = searchboxLocator.getAttribute("placeholder");
        System.out.println("Search Box Placeholder Text: " + placeholderText);
        return placeholderText;
    }

    public String CartOption() {
        Locator cartLocator = page.locator(cart);
        String cartText = cartLocator.innerText();
        System.out.println("Cart Option Text: " + cartText);
        return cartText;

    }

    public String BecomeASellerOption() {
        Locator becomeaSellerLocator = page.locator(becomeaSeller);
        String becomeaSellerText = becomeaSellerLocator.innerText();
        System.out.println("Become a Seller Option Text: " + becomeaSellerText);
        return becomeaSellerText;

    }

    public List<String> AboutFooterText(){

        page.waitForTimeout(1000);
        Locator aboutfooterContactusLocator = page.locator(aboutfooterContactus);
        System.out.println("Locator count " + aboutfooterContactusLocator.count());
        String aboutfooterContactusText = aboutfooterContactusLocator.textContent().trim();
        System.out.println("About Footer Contact Us Text: " + aboutfooterContactusText);


        Locator aboutfooterCareerLocator = page.locator(aboutfooterCareer);
        System.out.println("Locator count " + aboutfooterCareerLocator.count());
        String aboutfooterCareerText = aboutfooterCareerLocator.textContent().trim();
        System.out.println("About Footer Career Text: " + aboutfooterCareerText);

        return List.of(aboutfooterContactusText, aboutfooterCareerText);

    }
    }
