package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ElementHelper;

public class CartPage {

    private final WebDriver driver;
    private final ElementHelper helper;

    public CartPage(WebDriver driver){
        this.driver = driver;
        helper = new ElementHelper(driver);
    }

    private final By placeOrderBtn = By.xpath("//*[@id=\"page-wrapper\"]/div/div[2]/button");
    private final By iphone6Price = By.xpath("//*[@id=\"tbodyid\"]/tr/td[3]");

    public void proceedToCheckOut(){
        helper.click(placeOrderBtn);
    }

    public String getTotal(){
        return helper.waitVisible(iphone6Price).getText();
    }





}
