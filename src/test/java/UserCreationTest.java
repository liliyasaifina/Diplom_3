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
import static data.ApiEndpoints.LOGIN_USER;
import static io.restassured.RestAssured.given;
import static org.apache.hc.core5.http.HttpStatus.*;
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
        RestAssured.baseURI = "https://stellarburgers.education-services.ru";
        String json = String.format("{\"email\": \"%s\", \"password\": \"%s\"}", this.email, this.password);
        Response authorizationResponse = given()
                .header("Content-type", "application/json")
                .and()
                .body(json)
                .when()
                .post(LOGIN_USER).then()
                .extract().response();
        String accessTokenWithPrefix = authorizationResponse.jsonPath().getString("accessToken");
        if (accessToken != null && !accessToken.isEmpty()) {
            this.accessToken = accessTokenWithPrefix.replaceFirst("^Bearer\\s+", "");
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

