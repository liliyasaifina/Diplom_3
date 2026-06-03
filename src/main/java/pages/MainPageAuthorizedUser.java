package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPageAuthorizedUser {
    WebDriver driver;
    String personalAccountButtonMainPageAuthorizedUser = "//p[contains(text(),'Личный Кабинет')]";

    public MainPageAuthorizedUser(WebDriver driver){
        this.driver = driver;
    }

    public void clickPersonalAccountButton() {
        driver.findElement(By.xpath(personalAccountButtonMainPageAuthorizedUser)).click();
    }
}
