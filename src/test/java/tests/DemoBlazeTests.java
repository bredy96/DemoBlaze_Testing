package tests;

import base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DemoBlazeTests extends BaseTest {

    @Test @DisplayName("Check out flow")

    public void checkOutFlow(){
        HomePage home = new HomePage(driver);
        home.open();
        home.openIphone6();

        ProductPage prod = new ProductPage(driver);
        prod.addtoCart();
        prod.openCart();

        CartPage cart = new CartPage(driver);
        assertEquals("790",cart.getTotal());
        cart.proceedToCheckOut();

        PlaceOrderPage placeOrder = new PlaceOrderPage(driver);
        placeOrder.fillName("Max");
        placeOrder.fillCredentioal("Romania","Alesd");
        placeOrder.fillCardInfo("123412341234","02/30","2028");
        placeOrder.subbmit();
        String msg = placeOrder.getSuccesMessage();
        assertEquals("Thank you for your purchase!",msg);
        placeOrder.finishOrder();
    }

    @Test @DisplayName("Login flow")

    public void login(){
        HomePage home = new HomePage(driver);
        home.open();
        home.goToLogIn();

        LoginPage login = new LoginPage(driver);
        login.fillDateValide();
        login.clickLoginButton();
        assertTrue(login.logoutIconDisplayed());
    }

    @Test @DisplayName("Logout flow")

    public void logout(){
        HomePage home = new HomePage(driver);
        home.open();
        home.goToLogIn();

        LoginPage login = new LoginPage(driver);
        login.fillDateValide();
        login.clickLoginButton();
        login.clickLogout();
        assertTrue(login.loginIconDisplayed());
    }
}
