package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AuthorizationForm {
    WebDriver driver;
    String emailFieldAuthorizationForm = "//label[text()='Email']/following-sibling::input";
    String passwordFieldAuthorizationForm = "//input[@name='Пароль']";
    String enterButtonAuthorizationForm = "//button[contains(text(),'Войти')]";
    String registrationButtonAuthorizationForm = "//a[contains(text(),'Зарегистрироваться')]";
    String recoveryPasswordButtonAuthorizationForm = "//a[contains(text(),'Восстановить пароль')]";
    String authorizationFormWindow = "//main[@class='App_componentContainer__2JC2W']";

    public AuthorizationForm(WebDriver driver){
        this.driver = driver;
    }

    @Step("Заполнить поле Email в форме авторизации валидными данными")
    public void fillEmailField(String email) {
        driver.findElement(By.xpath(emailFieldAuthorizationForm)).sendKeys(email);
    }

    @Step("Заполнить поле Пароль в форме авторизации валидными данными")
    public void fillPasswordField(String password) {
        driver.findElement(By.xpath(passwordFieldAuthorizationForm)).sendKeys(password);
    }
    @Step("Нажать кнопку Войти в форме авторизации")
    public void clickEnterButton() {
        driver.findElement(By.xpath(enterButtonAuthorizationForm)).click();
    }

    @Step("Нажать кнопку Зарегистрироваться в форме авторизации")
    public void clickRegistrationButton() {
        driver.findElement(By.xpath(registrationButtonAuthorizationForm)).click();
    }

    @Step("Нажать кнопку Восстановить пароль в форме авторизации")
    public void clickRecoveryPasswordButton() {
        driver.findElement(By.xpath(recoveryPasswordButtonAuthorizationForm)).click();
    }

    @Step("Проверить отображение формы авторизации")
    public boolean isAuthorizationFormDisplayed(){
        WebElement authorizationForm = driver.findElement(By.xpath(authorizationFormWindow));
        return authorizationForm.isDisplayed();
    }
}
