package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ElementHelper;

public class LoginPage {

    private final WebDriver driver;
    private final ElementHelper helper;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        helper = new ElementHelper(driver);
    }

    private final By usernameField = By.id("loginusername");
    private final By passwordField = By.id("loginpassword");
    private final By loginButton = By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]");
    private final By logoutIcon = By.id("logout2");

    public void fillDateValide(){
        String usernameValid = "29082025max";
        String pwdValid = "123456";

        helper.insertText(usernameField,usernameValid);
        helper.insertText(passwordField,pwdValid);
    }

    public void clickLoginButton(){
        helper.click(loginButton);
    }

    public boolean logoutIconDisplayed(){
        return helper.isPresent(logoutIcon);
    }

    public boolean loginIconDisplayed(){
        return helper.isPresent(loginButton);
    }

    public void clickLogout(){
        helper.click(logoutIcon);
    }












}
