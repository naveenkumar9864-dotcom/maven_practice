package com.runner;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.By;
import com.Base.Base_Class;
import static com.Base.Base_Class.driver;

public class TestClass extends Base_Class {

    public static void main(String[] args) throws InterruptedException {
        launchBrowser("chrome");

        // 2. Unga application website URL-ah inga thooram pottu open pannunga
        // (E.g., "https://www.demoblaze.com/" illa nenga use panra site URL)
        launchUrl("https://www.demoblaze.com/");

        // Ithuக்கு அப்புறம் தான் unga paazhaya code lines irukanum:
        PageObjectManager pom = new PageObjectManager(driver);
        pom.getLoginPage().validLogin();


        // ----- ALERT & LOGIN FORM HANDLING BLOCK -----
        try {
            org.openqa.selenium.Alert alert = driver.switchTo().alert();
            System.out.println("Alert Vanthuruku: " + alert.getText());
            alert.accept(); // Alert box complete-ah handle aiyiduchu

            // CONSOLE-LA ORU CHINNA WAIT (Login window back set aாக)
            Thread.sleep(2000);

            // Login window popup-ஐ screen-ல இருந்து மூட Escape Key அமுக்குறோம்!
            org.openqa.selenium.interactions.Actions action = new org.openqa.selenium.interactions.Actions(driver);
            action.sendKeys(org.openqa.selenium.Keys.ESCAPE).perform();

            System.out.println("Login window dismissed successfully using Escape key.");
            Thread.sleep(2000); // System stabilize aaga chinna break

        } catch (org.openqa.selenium.NoAlertPresentException e) {
            System.out.println("moving to next step.");
        }
        // 3. Next product flows
        pom.getSearchPage().searchProduct();
        pom.getCartPage().navigateToCart();
        pom.getCartPage().clickPlaceOrder();
        pom.getCartPage().fillShippingForm();
        pom.getCartPage().verifyPurchaseAndLogout();

        // 4. Close the session safely
        if (driver != null) {
            driver.quit();
        }
    }
}