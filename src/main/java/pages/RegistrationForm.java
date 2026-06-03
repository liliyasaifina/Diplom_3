package pages;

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

    public void clickEnterButton() {
        driver.findElement(By.xpath(enterButtonRegistrationForm)).click();
    }

    public void fillNameField(String name) {
        driver.findElement(By.xpath(nameFieldRegistrationFor)).sendKeys(name);
    }
    public void fillEmailField(String email) {
        driver.findElement(By.xpath(emailFieldRegistrationForm)).sendKeys(email);
    }

    public void fillPasswordField(String password) {
        driver.findElement(By.xpath(passwordFieldRegistrationForm)).sendKeys(password);
    }

    public void clickRegisterButton() {
        driver.findElement(By.xpath(registerButtonRegistrationForm)).click();
    }

    public void invalidPasswordEnter() {
        driver.findElement(By.xpath(passwordFieldRegistrationForm)).sendKeys("K123");
    }

    public boolean isErrorMessageDisplayed(){
        WebElement errorMessage = driver.findElement(By.xpath(errorMessageRegistrationForm));
        return errorMessage.isDisplayed();
    }
}
