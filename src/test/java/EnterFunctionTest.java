import api.UserApi;
import com.github.javafaker.Faker;
import data.RegisterUserData;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.FillFormsSteps;
import static org.junit.Assert.assertTrue;


public class EnterFunctionTest extends BaseUITest {

    private final UserApi userApi = new UserApi();
    private String accessToken;
    public String email;
    private String password;

    @Before
    public void createUser() {
        Faker faker = new Faker();
        this.email = faker.internet().emailAddress();
        String name = faker.name().fullName();
        this.password = faker.name().firstName() + "123";
        RegisterUserData request = new RegisterUserData(email, password,name);
        this.accessToken = userApi.registerUser(request);
            }

    @Test
    @DisplayName("Button Log in to your account test")
    @Description("Successful entrance into account via button Log in to your account on Main page")
    public void successfulMainPageEnterAccountEntranceTest(){
        String email = this.email;
        String password = this.password;

        mainPage.clickLogIntoAccountButton();
        FillFormsSteps fillFormsSteps = new FillFormsSteps(driver);
        fillFormsSteps.fillAuthorizationForm(email, password);
        mainPageAuthorizedUser.clickPersonalAccountButton();
        accountPage.isAccountPageDisplayed();
        assertTrue(accountPage.isAccountPageDisplayed());
    }

    @Test
    @DisplayName("Button Personal account test")
    @Description("Successful entrance into account via button Personal account on Main page")
    public void successfulMainPagePersonalAccountEntranceTest(){
        String email = this.email;
        String password = this.password;

        mainPage.clickPersonalAccountButton();
        FillFormsSteps fillFormsSteps = new FillFormsSteps(driver);
        fillFormsSteps.fillAuthorizationForm(email, password);
        mainPageAuthorizedUser.clickPersonalAccountButton();
        accountPage.isAccountPageDisplayed();
        assertTrue(accountPage.isAccountPageDisplayed());
    }

    @Test
    @DisplayName("Registration form button Enter test")
    @Description("Successful entrance into account via button Enter in Registration form")
    public void successfulRegistrationFormEntranceTest(){
        String email = this.email;
        String password = this.password;

        mainPage.clickPersonalAccountButton();
        authorizationForm.clickRegistrationButton();
        registrationForm.clickEnterButton();
        FillFormsSteps fillFormsSteps = new FillFormsSteps(driver);
        fillFormsSteps.fillAuthorizationForm(email, password);
        mainPageAuthorizedUser.clickPersonalAccountButton();
        accountPage.isAccountPageDisplayed();
        assertTrue(accountPage.isAccountPageDisplayed());
    }

    @Test
    @DisplayName("Password recovery form button Enter test")
    @Description("Successful entrance into account via button Enter Password recovery form")
    public void successfulRecoveryFormEntranceTest(){
        String email = this.email;
        String password = this.password;

        mainPage.clickPersonalAccountButton();
        authorizationForm.clickRecoveryPasswordButton();
        recoveryPasswordForm.clickEnterButton();
        FillFormsSteps fillFormsSteps = new FillFormsSteps(driver);
        fillFormsSteps.fillAuthorizationForm(email, password);
        mainPageAuthorizedUser.clickPersonalAccountButton();
        accountPage.isAccountPageDisplayed();
        assertTrue(accountPage.isAccountPageDisplayed());
    }

    @After
    public void cleanUp () {
        if (accessToken != null && !accessToken.isEmpty()) {
            userApi.deleteUser(accessToken);
        } else {
            System.out.println("Токен не найден");
        }
    }
}
