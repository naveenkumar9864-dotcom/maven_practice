package com.pageobjectmodel;

import com.Base.Base_Class;
import com.interfaceelements.LoginPageInterfaceElements;
import com.utility.FileReaderManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import  static com.Base.Base_Class.*;
import static com.interfaceelements.LoginPageInterfaceElements.*;

public class LoginPage extends Base_Class implements LoginPageInterfaceElements {
    @FindBy(linkText="Log in")
    private static WebElement loginLink;
    @FindBy(id="loginusername")
    private static WebElement userNameId;
    @FindBy(id="loginpassword")
    private static WebElement passwordId;
    @FindBy(xpath="//button[text()='Log in']")
    private static WebElement signin;
    @FindBy(id="nameofuser")
    private static WebElement titleId;
    public LoginPage(){
        PageFactory.initElements(driver, this);
    }
    public static void validLogin()throws InterruptedException{
        clickOnElement(loginLink);
        Thread.sleep(2000);
        passInput(userNameId, "test.sakthiuma");
        passInput(passwordId, "sakthi");
        clickOnElement(signin);
        Thread.sleep(2000);
        System.out.println("Logged In User Profile");

    }
}
