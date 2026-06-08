package com.Base;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class Base_Class {
    //driver declaration
    public static  WebDriver driver;
    //Browser Launch Selection engine
    public static void launchBrowser(String browser){
        if(browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }else if(browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        //url navigator
    public static void launchUrl(String url){
        driver.get(url);
    }
    //Reusable click Action
    public static void clickOnElement(WebElement element){
        element.click();
    }
    //Reusable Input sender
    public static void passInput(WebElement element,String value){
        element.sendKeys(value);
    }
    //Reusable Text Grabber
    public static void getTextValue(WebElement element){
        String text = element.getText();
        System.out.println("Captured Text Output:"+text);
    }

    }

