package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountPage {
    WebDriver driver;
    String accountWindow = "//a[contains(text(),'Профиль')]";

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Проверить отображение страницы личного кабинета")
    public boolean isAccountPageDisplayed(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(accountWindow)));
        WebElement accountPage = driver.findElement(By.xpath(accountWindow));
        return accountPage.isDisplayed();
    }
}
