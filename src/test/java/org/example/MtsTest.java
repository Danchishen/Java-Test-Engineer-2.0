package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MtsTest {

    private WebDriver driver;
    private MtsPage mtsPage; // Объявляем класс страницы

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Инициализируем Page Object
        mtsPage = new MtsPage(driver);

        driver.get("https://mts.by");

        // Закрываем куки сразу при входе
        mtsPage.closeCookieIfExists();
    }

    @Test
    void testBlockTitle() {
        String expectedTitle = "ОНЛАЙН ПОПОЛНЕНИЕ\nБЕЗ КОМИССИИ";
        assertEquals(expectedTitle, mtsPage.getBlockTitleText());
    }

    @Test
    void testPaymentLogos() {
        List<WebElement> logos = mtsPage.getPaymentLogos();
        assertFalse(logos.isEmpty(), "Логотипы платёжных систем не найдены на странице");

        for (WebElement logo : logos) {
            assertTrue(logo.isDisplayed(), "Один из логотипов почему-то скрыт");
        }
    }

    @Test
    void testMoreInfoLink() {
        mtsPage.clickMoreInfoLink();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("help/poryadok-oplaty-i-bezopasnost"));

        assertTrue(driver.getCurrentUrl().contains("help/poryadok-oplaty-i-bezopasnost"));
    }

    @Test
    void testSubmitForm() {
        mtsPage.fillForm("297777777", "10");
        mtsPage.clickSubmit();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
