package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.AuthorizationForm;
import pages.RegistrationForm;

public class FillFormsSteps {
    WebDriver driver;
    AuthorizationForm authorizationForm;
    RegistrationForm registrationForm;

    public FillFormsSteps(WebDriver driver){
        this.driver = driver;
        this.authorizationForm =new AuthorizationForm(driver);
        this.registrationForm = new RegistrationForm(driver);
    }

    public void fillAuthorizationForm (String email, String password) {
       authorizationForm.fillEmailField(email);
       authorizationForm.fillPasswordField(password);
       authorizationForm.clickEnterButton();
    }

    public void succsessfulFillingRegistrationForm(String name, String email, String password){
      registrationForm.fillNameField(name);
      registrationForm.fillEmailField(email);
      registrationForm.fillPasswordField(password);
      registrationForm.clickRegisterButton();
    }

    public void unsuccsessfulFillingRegistrationForm(String name, String email){
        registrationForm.fillNameField(name);
        registrationForm.fillEmailField(email);
        registrationForm.invalidPasswordEnter();
        registrationForm.clickRegisterButton();
    }
}
