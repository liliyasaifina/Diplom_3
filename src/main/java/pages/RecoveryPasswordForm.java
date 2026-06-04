package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RecoveryPasswordForm {
    WebDriver driver;
    String enterButtonRecoveryPasswordForm = "//a[contains(text(),'Войти')]";

    public RecoveryPasswordForm(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Нажать кнопку Войти в форме восстановления пароля")
    public void clickEnterButton() {
        driver.findElement(By.xpath(enterButtonRecoveryPasswordForm)).click();
    }

}
