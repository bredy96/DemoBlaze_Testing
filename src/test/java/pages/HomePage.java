package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementHelper;

public class HomePage {

    private final WebDriver driver;
    private final ElementHelper helper;

    public HomePage(WebDriver driver){
        this.driver = driver;
        helper = new ElementHelper(driver);
    }

    private final By iphone6 = By.xpath("//*[@id=\"tbodyid\"]/div[5]/div/div/h4/a");
    private final By loginIcon = By.id("login2");

    public void open(){
        String url = "https://demoblaze.com/";
        driver.get(url);
    }

    public void openIphone6(){
        helper.click(iphone6);
    }

    public void goToLogIn(){
        helper.click(loginIcon);
    }









}
