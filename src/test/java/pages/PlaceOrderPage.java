package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementHelper;

public class PlaceOrderPage {

    private final WebDriver driver;
    private final ElementHelper helper;

    public PlaceOrderPage(WebDriver driver){
        this.driver = driver;
        helper = new ElementHelper(driver);
    }

    private final By nameField = By.id("name");
    private final By countryField = By.id("country");
    private final By cityField = By.id("city");
    private final By creditCardField = By.id("card");
    private final By monthField = By.id("month");
    private final By yearField = By.id("year");
    private final By purchaseBtn = By.xpath("//*[@id=\"orderModal\"]/div/div/div[3]/button[2]");
    private final By thankYouMessage = By.cssSelector("body > div.sweet-alert.showSweetAlert.visible > h2");
    private final By okButton = By.xpath("/html/body/div[10]/div[7]/div/button");

    public void fillName(String name){
        helper.insertText(nameField,name);
    }

    public void fillCredentioal(String country, String city){
        helper.insertText(countryField, country);
        helper.insertText(cityField, city);
    }

    public void fillCardInfo(String cardNr, String month, String year){
        helper.insertText(creditCardField,cardNr);
        helper.insertText(monthField,month);
        helper.insertText(yearField,year);
    }

    public void subbmit(){
        helper.click(purchaseBtn);
    }

    public String getSuccesMessage(){
        return helper.waitVisible(thankYouMessage).getText();
    }

    public void finishOrder(){
        helper.click(okButton);
    }
}
