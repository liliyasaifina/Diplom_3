import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import static org.junit.Assert.assertTrue;

public class SectionConstructorTest extends BaseUITest {

    @Test
    @DisplayName("Navigation to buns section test")
    @Description("Successful transition to buns section on Main page")
    public void transitionToBunsSectionTest() {
        if (mainPage.isBunSectionActive()) {
            mainPage.clickInactiveFillingsSection();
        }
        mainPage.clickInactiveBunsSection();
        assertTrue(mainPage.isBunSectionActive());
    }

    @Test
    @DisplayName("Navigation to sauces section test")
    @Description("Successful transition to sauces section on Main page")
    public void transitionToSaucesSectionTest() {
        if (mainPage.isSaucesSectionActive()) {
            mainPage.clickInactiveFillingsSection();
        }
        mainPage.clickInactiveSaucesSection();
        assertTrue(mainPage.isSaucesSectionActive());
    }

    @Test
    @DisplayName("Navigation to fillings section test")
    @Description("Successful transition to fillings section on Main page")
    public void transitionToFillingsSectionTest() {
        if (mainPage.isFillingsSectionActive()) {
            mainPage.clickInactiveSaucesSection();
        }
        mainPage.clickInactiveFillingsSection();
        assertTrue(mainPage.isFillingsSectionActive());
    }
}