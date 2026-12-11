package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Açılan modalda Azərbaycan dili seçimi
    private final By languagePopupButton =
            By.cssSelector(".language-change-popup__primary-button");

    // Kiçik search input
    @FindBy(css = ".header__search-trigger")
    private WebElement searchTrigger;

    // Böyük search input
    @FindBy(id = "header-search-autocomplete")
    private WebElement searchInput;

    // Axtar düyməsi
    private final By searchButton =
            By.cssSelector(".header__search-form__search-btn");

    // Məhsul nəticələri
    private final By searchResults =
            By.cssSelector(".product-card__swiper-0");


    public HomePage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        PageFactory.initElements(driver, this);
    }

    public void closeLanguagePopup() {

        try {
            WebDriverWait shortWait =
                    new WebDriverWait(driver, Duration.ofSeconds(3));

            shortWait.until(
                    ExpectedConditions.elementToBeClickable(languagePopupButton)
            ).click();

            // Modalın bağlanmasını gözlə
            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            languagePopupButton
                    )
            );

        } catch (TimeoutException e) {
            System.out.println("Language modal görünmədi.");
        }
    }


    // Məhsul axtarışı
    public void searchProduct(String productName) {

        // 1. Modalı yoxla və bağla
        closeLanguagePopup();

        // 2. Kiçik search xanasına klik
        wait.until(
                ExpectedConditions.elementToBeClickable(searchTrigger)
        ).click();

        // 3. Böyük search inputun açılmasını gözlə
        wait.until(
                ExpectedConditions.visibilityOf(searchInput)
        );

        // 4. Məhsul adını yaz
        searchInput.sendKeys(productName);

        // 5. Axtar düyməsinə klik
        wait.until(
                ExpectedConditions.elementToBeClickable(searchButton)
        ).click();

        // 6. Axtarış səhifəsinin açılmasını gözlə
        wait.until(
                ExpectedConditions.urlContains("/arama")
        );
    }

    // Məhsul nəticələrinin görünüb-görünmədiyini yoxla


    public boolean isSearchResultDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".product-card__image--item")
                )
        ).isDisplayed();
    }
}
