import com.github.javafaker.Faker;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.FillFormsSteps;
import static data.ApiEndpoints.DELETE_USER;
import static data.ApiEndpoints.REGISTER_USER;
import static io.restassured.RestAssured.given;
import static org.apache.hc.core5.http.HttpStatus.*;
import static org.junit.Assert.assertTrue;


public class EnterFunctionTest extends BaseUITest {

    private String accessToken;
    public String email;
    private String password;

    @Before
         public void createUser() {
        Faker faker = new Faker();
        String email = faker.internet().emailAddress();
        this.email = email;
        String name = faker.name().fullName();
        String password = faker.name().firstName() + "123";
        this.password = password;
        RestAssured.baseURI = URL;
        String json = String.format("{\"email\": \"%s\", \"password\": \"%s\", \"name\": \"%s\"}", email, password, name);
        Response registrationResponse = given()
                .header("Content-type", "application/json")
                .body(json)
                .when()
                .post(REGISTER_USER)
                .then().statusCode(SC_OK)
                .extract().response();
        String accessTokenWithPrefix = registrationResponse.jsonPath().getString("accessToken");
        this.accessToken = accessTokenWithPrefix.replaceFirst("^Bearer\\s+", "");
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
            given()
                    .header("Authorization", "Bearer " + accessToken)
                    .header("Content-Type", "application/json")
                    .when()
                    .delete(DELETE_USER)
                    .then()
                    .statusCode(SC_ACCEPTED)
                    .extract().response();
        } else {
            System.out.println("Токен не найден");
        }
    }
}
