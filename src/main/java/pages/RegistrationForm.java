package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegistrationForm {
    WebDriver driver;
    String errorMessageRegistrationForm = "//p[@class='input__error text_type_main-default']";
    String enterButtonRegistrationForm = "//a[contains(text(),'Войти')]";
    String nameFieldRegistrationFor = "//label[text()='Имя']/following-sibling::input";
    String emailFieldRegistrationForm = "//label[text()='Email']/following-sibling::input";
    String passwordFieldRegistrationForm = "//input[@name='Пароль']";
    String registerButtonRegistrationForm = "//button[text()='Зарегистрироваться']";

    public RegistrationForm(WebDriver driver){
        this.driver = driver;
    }

    @Step("Нажать кнопку Войти в форме регистрации")
    public void clickEnterButton() {
        driver.findElement(By.xpath(enterButtonRegistrationForm)).click();
    }

    @Step("Заполнить поле Имя в форме регистрации валидными данными")
    public void fillNameField(String name) {
        driver.findElement(By.xpath(nameFieldRegistrationFor)).sendKeys(name);
    }

    @Step("Заполнить поле Email в форме регистрации валидными данными")
    public void fillEmailField(String email) {
        driver.findElement(By.xpath(emailFieldRegistrationForm)).sendKeys(email);
    }

    @Step("Заполнить поле Пароль в форме регистрации валидными данными")
    public void fillPasswordField(String password) {
        driver.findElement(By.xpath(passwordFieldRegistrationForm)).sendKeys(password);
    }

    @Step("Нажать кнопку Зарегистрироваться в форме регистрации")
    public void clickRegisterButton() {
        driver.findElement(By.xpath(registerButtonRegistrationForm)).click();
    }

    @Step("Ввести в поле Пароль в форме регистрации невалидное (меньше 6 символов) значение")
    public void invalidPasswordEnter() {
        driver.findElement(By.xpath(passwordFieldRegistrationForm)).sendKeys("K123");
    }

    @Step("Проверить отображается ли сообщение об ошибке под полем Пароль")
    public boolean isErrorMessageDisplayed(){
        WebElement errorMessage = driver.findElement(By.xpath(errorMessageRegistrationForm));
        return errorMessage.isDisplayed();
    }
}
