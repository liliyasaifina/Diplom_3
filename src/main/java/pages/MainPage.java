package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MainPage {
    WebDriver driver;
    String LogIntoAccountButtonMainPage = "//button[contains(text(),'Войти в аккаунт')]";
    String personalAccountButtonMainPage = "//p[contains(text(),'Личный Кабинет')]";
    String activeBunSectionMainPage = ".tab_tab__1SPyG.tab_tab_type_current__2BEPc.pt-4.pr-10.pb-4.pl-10.noselect";
    String inactiveFillingSectionMainPage = "body > div:nth-child(2) > div:nth-child(1) > main:nth-child(2) > section:nth-child(1) > div:nth-child(2) > div:nth-child(3)";
    String inactiveBunSectionMainPage = "body > div:nth-child(2) > div:nth-child(1) > main:nth-child(2) > section:nth-child(1) > div:nth-child(2) > div:nth-child(1)";
    String activeSaucesSectionMainPage = ".tab_tab__1SPyG.tab_tab_type_current__2BEPc.pt-4.pr-10.pb-4.pl-10.noselect";
    String inactiveSaucesSectionMainPage = "body > div:nth-child(2) > div:nth-child(1) > main:nth-child(2) > section:nth-child(1) > div:nth-child(2) > div:nth-child(2)";
    String activeFillingsSectionMainPage = ".tab_tab__1SPyG.tab_tab_type_current__2BEPc.pt-4.pr-10.pb-4.pl-10.noselect";


   public MainPage(WebDriver driver){
       this.driver = driver;
   }

    @Step("Нажать кнопку Войти в аккаунт на главной странице")
    public void clickLogIntoAccountButton() {
        driver.findElement(By.xpath(LogIntoAccountButtonMainPage)).click();
    }

    @Step("Нажать кнопку Личный кабинет на главной странице")
    public void clickPersonalAccountButton() {
        driver.findElement(By.xpath(personalAccountButtonMainPage)).click();
    }

    @Step("Проверить является ли окно Булки активным")
    public boolean isBunSectionActive(){
        WebElement activeBunSection = driver.findElement(By.cssSelector(activeBunSectionMainPage));
        return activeBunSection.isDisplayed();
    }

    @Step("Выбрать кликом раздел Начинки на главной странице")
    public void clickInactiveFillingsSection() {
        driver.findElement(By.cssSelector(inactiveFillingSectionMainPage)).click();
    }

    @Step("Выбрать кликом раздел Булки на главной странице")
    public void clickInactiveBunsSection() {
        driver.findElement(By.cssSelector(inactiveBunSectionMainPage)).click();
    }

    @Step("Проверить является ли окно Соусы активным")
    public boolean isSaucesSectionActive(){
        WebElement activeSaucesSection = driver.findElement(By.cssSelector(activeSaucesSectionMainPage));
        return activeSaucesSection.isDisplayed();
    }

    @Step("Выбрать кликом раздел Соусы на главной странице")
    public void clickInactiveSaucesSection() {
        driver.findElement(By.cssSelector(inactiveSaucesSectionMainPage)).click();
    }

    @Step("Проверить является ли окно Начинки активным")
    public boolean isFillingsSectionActive(){
        WebElement activeFillingSection = driver.findElement(By.cssSelector(activeFillingsSectionMainPage));
        return activeFillingSection.isDisplayed();
    }
}
