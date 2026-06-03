import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.*;

import java.io.File;

public class BaseUITest {
    public static final String URL ="https://stellarburgers.education-services.ru" ;
    WebDriver driver;
    MainPage mainPage;
    AuthorizationForm authorizationForm;
    AccountPage accountPage;
    MainPageAuthorizedUser mainPageAuthorizedUser;
    RegistrationForm registrationForm;
    RecoveryPasswordForm recoveryPasswordForm;

    @Before
    public void startBrowser(){
        String browser = System.getProperty("browser", "chrome");
        if (browser.equals("chrome")){
            startBrowserChrome();
        } else if(browser.equals("yandex")) {
            startBrowserYandex();
             }
        openMainPage();
           }

    public void openMainPage(){
        driver.get(URL);
    }
    public void startBrowserChrome(){

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origin=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        driver = new ChromeDriver(options);
        mainPage = new MainPage(driver);
        authorizationForm = new AuthorizationForm(driver);
        accountPage = new AccountPage(driver);
        mainPageAuthorizedUser = new MainPageAuthorizedUser(driver);
        registrationForm = new RegistrationForm(driver);
        recoveryPasswordForm = new RecoveryPasswordForm(driver);
    }

    public void startBrowserYandex() {
        System.setProperty("webdriver.chrome.driver", "C:/Users/Liliya/Downloads/yandexdriver-26.4.3.894-win64/yandexdriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origin=*");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        driver = new ChromeDriver(options);
        mainPage = new MainPage(driver);
        authorizationForm = new AuthorizationForm(driver);
        accountPage = new AccountPage(driver);
        mainPageAuthorizedUser = new MainPageAuthorizedUser(driver);
        registrationForm = new RegistrationForm(driver);
        recoveryPasswordForm = new RecoveryPasswordForm(driver);
    }

    @After
    public void tearDown () {
        driver.quit();
    }
}

