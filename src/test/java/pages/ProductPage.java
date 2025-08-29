package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ElementHelper;

public class ProductPage {

    private final WebDriver driver;
    private final ElementHelper helper;

    public ProductPage(WebDriver driver){
        this.driver = driver;
        helper = new ElementHelper(driver);
    }

    private final By addToCartBtn = By.xpath("//*[@id=\"tbodyid\"]/div[2]/div/a");
    private final By cartIcon = By.id("cartur");

    public void addtoCart(){
        WebElement btn = helper.waitClickable(addToCartBtn);
        btn.click();
    }

    public void openCart(){
        helper.click(cartIcon);
    }


}
