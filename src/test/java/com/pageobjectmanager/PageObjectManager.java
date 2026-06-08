package com.pageobjectmanager;

import com.pageobjectmodel.CartPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchPage;
import org.openqa.selenium.WebDriver;

import static com.Base.Base_Class.driver;

public class PageObjectManager {
    private LoginPage loginPage;
    private SearchPage searchPage;
    private CartPage cartPage;
    private static PageObjectManager pageObjectManager;

    public PageObjectManager(WebDriver driver) {
        // Private constructor for Singleton pattern
    }

    public static PageObjectManager getPageObjectManager() {
        if (pageObjectManager == null) {
            pageObjectManager = new PageObjectManager(driver);
        }
        return pageObjectManager;
    }

    public LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    public SearchPage getSearchPage() {
        if (searchPage == null) {
            searchPage = new SearchPage();
        }
        return searchPage;
    }

    public CartPage getCartPage() {
        if (cartPage == null) {
            cartPage = new CartPage();
        }
        return cartPage;
    }

}
