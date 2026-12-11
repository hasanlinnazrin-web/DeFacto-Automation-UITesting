package Tests;

import Base.BaseTest;
import Pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void searchProductTest() {

        HomePage homePage = new HomePage(driver);
        homePage.searchProduct("ayaqqabi");

        Assert.assertTrue(
                homePage.isSearchResultDisplayed(),
                "Axtarış nəticələri göstərilmədi!"
        );
    }
}