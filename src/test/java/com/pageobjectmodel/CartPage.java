package com.pageobjectmodel;

import com.Base.Base_Class;
import com.interfaceelements.CartPageInterfaceElements;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends Base_Class implements CartPageInterfaceElements {
    @FindBy(id=cartMenu_id) private static WebElement cartMenu;
    @FindBy(xpath=placeOrderBtn_xpath) private static WebElement placeOrderBtn;
    @FindBy(id=name_id) private static WebElement nameId;
    @FindBy(id=country_id) private static WebElement countryId;
    @FindBy(id=city_id) private static WebElement cityId;
    @FindBy(id=card_id) private static WebElement cardId;
    @FindBy(id=mobile_id) private static WebElement mobileId;
    @FindBy(id=year_id) private static WebElement yearId;
    @FindBy(xpath = purchaseBtn_xpath) private static WebElement purchaseBtn;
    @FindBy(xpath=successMessage_xpath) private static WebElement successMessage;
    @FindBy(xpath = orderDetails_xpath) private static WebElement orderDetails;
    @FindBy(xpath = okBtn_xpath) private static WebElement okBtn;
    @FindBy(id=logoutMenu_id) private static WebElement logoutMenu;
    public CartPage() {
        PageFactory.initElements(driver, this);
    }
    public static void navigateToCart() throws InterruptedException {
        clickOnElement(cartMenu);
        Thread.sleep(2000);
    }
    public static void clickPlaceOrder() throws InterruptedException {
        clickOnElement(placeOrderBtn);
        Thread.sleep(2000);
    }
    public static void fillShippingForm() throws InterruptedException {
        passInput(nameId,"Sakthi");
        passInput(countryId,"India");
        passInput(cityId,"Chennai");
        passInput(yearId,"2026");
        passInput(cardId,"7867-4567-xxxx-xxxx");
        passInput(mobileId,"9876543210");
        clickOnElement(purchaseBtn);
        Thread.sleep(2000);
    }
    public static void verifyPurchaseAndLogout() throws InterruptedException {
        System.out.println("----Order Receipt Information ");
        getTextValue(orderDetails);
        getTextValue(orderDetails);
        System.out.println("--------------");
        clickOnElement(okBtn);
        Thread.sleep(2000);
        clickOnElement(logoutMenu);
    }
}
