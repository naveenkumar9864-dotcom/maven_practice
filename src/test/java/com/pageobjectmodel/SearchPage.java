package com.pageobjectmodel;

import com.Base.Base_Class;
import com.interfaceelements.LoginPageInterfaceElements;
import com.interfaceelements.SearchPageInterfaceElements;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage extends Base_Class implements SearchPageInterfaceElements {
    @FindBy(xpath = laptopCategory_xpath)
    private static WebElement laptopCategory;
    @FindBy(xpath = sonyLaptop_xpath)
    private static WebElement sonyLaptop;
    @FindBy(xpath = addToCartBtn_xpath)
    private static WebElement addToCartBtn;
    public SearchPage() {
        PageFactory.initElements(driver, this);
    }
    public static void searchProduct()throws InterruptedException {
        clickOnElement(laptopCategory);
        Thread.sleep(2000);
        clickOnElement(sonyLaptop);
        Thread.sleep(2000);
        clickOnElement(addToCartBtn);
        Thread.sleep(2000);
        //handling by JavaScript Alert and product add
        Alert alert=driver.switchTo().alert();
        System.out.println("Alert Message: "+alert.getText());
        alert.accept();
        Thread.sleep(2000);
    }
}
