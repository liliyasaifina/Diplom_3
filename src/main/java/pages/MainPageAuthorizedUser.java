package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPageAuthorizedUser {
    WebDriver driver;
    String personalAccountButtonMainPageAuthorizedUser = "//p[contains(text(),'Личный Кабинет')]";

    public MainPageAuthorizedUser(WebDriver driver){
        this.driver = driver;
    }

    @Step("Нажать на кнопку Личный кабинет на главной странице при условии, что пользователь уже авторизован")
    public void clickPersonalAccountButton() {
        driver.findElement(By.xpath(personalAccountButtonMainPageAuthorizedUser)).click();
    }
}
