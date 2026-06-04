import api.UserApi;
import com.github.javafaker.Faker;
import data.LoginUserData;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.FillFormsSteps;
import static org.junit.Assert.assertTrue;

public class UserCreationTest extends BaseUITest {

    private String accessToken;
    public String email;
    private String password;
    private String name;

    @Before
    public  void  createData() {
        Faker faker = new Faker();
        this.email = faker.internet().emailAddress();
        this.name = faker.name().fullName();
        this.password = faker.name().firstName() + "123";

    }

    @Test
    @DisplayName("Positive user creation test")
    @Description("Successful User creation with valid data")
    public void successfulUserCreationTest() {
        mainPage.clickPersonalAccountButton();
        authorizationForm.clickRegistrationButton();
        FillFormsSteps fillFormsSteps = new FillFormsSteps(driver);
        fillFormsSteps.succsessfulFillingRegistrationForm(name, email, password);
        assertTrue(authorizationForm.isAuthorizationFormDisplayed());
    }

    @Test
    @DisplayName("Negative user creation test")
    @Description("Unsuccessful User creation with invalid password (shoter than 6 symbols)")
    public void errorInvalidPasswordTest() {
        mainPage.clickPersonalAccountButton();
        authorizationForm.clickRegistrationButton();
        FillFormsSteps fillFormsSteps = new FillFormsSteps(driver);
        fillFormsSteps.unsuccsessfulFillingRegistrationForm(name, email);
        assertTrue(registrationForm.isErrorMessageDisplayed());
    }

    @After
    public void cleanUp(){
        UserApi userApi = new UserApi();
        LoginUserData loginData = new LoginUserData(this.email, this.password);
        String token = userApi.loginUser(loginData);

        if (accessToken != null && !accessToken.isEmpty()) {
            userApi.deleteUser(token);
        } else {
            System.out.println("Токен не найден");
        }
    }
}

