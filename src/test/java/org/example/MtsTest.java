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
    private MtsPage mtsPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        mtsPage = new MtsPage(driver);

        driver.get("https://mts.by");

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
        assertTrue(wait.until(ExpectedConditions.urlContains("help/poryadok-oplaty-i-bezopasnost")));

    }

    @Test
    void testSubmitForm() {
        mtsPage.fillForm("297777777", "10");
        mtsPage.clickSubmit();
    }

    @Test
    void testPlaceholdersForEachService() throws InterruptedException {
        assertEquals("Номер телефона", mtsPage.getFirstFieldPlaceholder());
        assertEquals("Сумма", mtsPage.getSumFieldPlaceholder());
        assertEquals("E-mail для отправки чека", mtsPage.getEmailFieldPlaceholder());

        mtsPage.selectService("Интернет");
        Thread.sleep(500);

        assertEquals("Номер абонента", mtsPage.getFirstFieldPlaceholder());
        assertEquals("Сумма", mtsPage.getSumFieldPlaceholder());
        assertEquals("E-mail для отправки чека", mtsPage.getEmailFieldPlaceholder());

        mtsPage.selectService("Рассрочка");
        Thread.sleep(500);

        assertEquals("Номер счета на 44", mtsPage.getFirstFieldPlaceholder());
        assertEquals("Сумма", mtsPage.getSumFieldPlaceholder());
        assertEquals("E-mail для отправки чека", mtsPage.getEmailFieldPlaceholder());

        mtsPage.selectService("Задолженность");
        Thread.sleep(500);

        assertEquals("Номер счета на 2073", mtsPage.getFirstFieldPlaceholder());
        assertEquals("Сумма", mtsPage.getSumFieldPlaceholder());
        assertEquals("E-mail для отправки чека", mtsPage.getEmailFieldPlaceholder());
    }

    @Test
    void testPaymentFormVerification() {
        mtsPage.fillForm("297777777", "10");
        mtsPage.clickSubmit();

        mtsPage.switchToPaymentFrame();

        assertTrue(mtsPage.getPaymentSumText().contains("10.00"), "Сумма на странице оплаты не совпадает");
        assertTrue(mtsPage.getPaymentPhoneText().contains("297777777"), "Номер телефона на странице оплаты не совпадает");
        assertTrue(mtsPage.getPaymentButtonText().contains("10.00"), "Сумма на кнопке оплаты не совпадает");

        assertEquals("Номер карты", mtsPage.getCardNumberLabelText());
        assertEquals("Срок действия", mtsPage.getCardExpDateLabelText());
        assertEquals("CVC", mtsPage.getCardCvcLabelText());
        assertEquals("Имя и фамилия на карте", mtsPage.getCardHolderLabelText());

        List<WebElement> bankLogos = mtsPage.getFramePaymentLogos();
        assertFalse(bankLogos.isEmpty(), "Иконки платежных систем в окне оплаты не найдены");
        for (WebElement logo : bankLogos) {
            assertTrue(logo.isDisplayed(), "Одна из иконок платежных систем в окне оплаты не отображается");
        }
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}