package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RecoveryPasswordForm {
    WebDriver driver;
    String enterButtonRecoveryPasswordForm = "//a[contains(text(),'Войти')]";

    public RecoveryPasswordForm(WebDriver driver) {
        this.driver = driver;
    }

    public void clickEnterButton() {
        driver.findElement(By.xpath(enterButtonRecoveryPasswordForm)).click();
    }

}
