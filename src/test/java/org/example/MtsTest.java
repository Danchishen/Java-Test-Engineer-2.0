package org.example;

import io.qameta.allure.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Feature("Тестирование функционала оплаты на сайте МТС")
public class MtsTest {

    private WebDriver driver;
    private MtsPage mtsPage;

    @BeforeEach
    @Step("Подготовка окружения: Запуск браузера и переход на главную страницу")
    void setUp() {
        // пробую убрать визуал, для более быстрой работы, сайт иногда работает только через VPN (медленно)
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-gpu");

        driver = new ChromeDriver(options);
        mtsPage = new MtsPage(driver);
        driver.get("https://mts.by");
        mtsPage.closeCookieIfExists();
    }
    @Test
    @Story("Проверка UI элементов блока пополнения (ДЗ 2.9)")
    @Description("Проверяет корректность отображения заголовка блока онлайн-пополнения без комиссии.")
    @Severity(SeverityLevel.NORMAL)
    void testBlockTitle() {
        String expectedTitle = "ОНЛАЙН ПОПОЛНЕНИЕ\nБЕЗ КОМИССИИ";
        assertEquals(expectedTitle, mtsPage.getBlockTitleText());
    }

    @Test
    @Story("Проверка UI элементов блока пополнения (ДЗ 2.9)")
    @Description("Проверяет доступность и отображение всех логотипов платежных систем партнеров.")
    @Severity(SeverityLevel.NORMAL)
    void testPaymentLogos() {
        List<WebElement> logos = mtsPage.getPaymentLogos();
        assertFalse(logos.isEmpty(), "Логотипы платёжных систем не найдены на странице");

        for (WebElement logo : logos) {
            assertTrue(logo.isDisplayed(), "Один из логотипов почему-то скрыт");
        }
    }

    @Test
    @Story("Проверка UI элементов блока пополнения (ДЗ 2.9)")
    @Description("Проверяет корректность ссылки перехода к правилам оплаты и безопасности сервиса.")
    @Severity(SeverityLevel.CRITICAL)
    void testMoreInfoLink() {
        mtsPage.clickMoreInfoLink();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        assertTrue(wait.until(ExpectedConditions.urlContains("help/poryadok-oplaty-i-bezopasnost")));
    }

    @Test
    @Story("Взаимодействие с формой оплаты")
    @Description("Простой тест на заполнение полей связи и клик по кнопке отправки формы.")
    @Severity(SeverityLevel.CRITICAL)
    void testSubmitForm() {
        mtsPage.fillForm("297777777", "10");
        mtsPage.clickSubmit();
    }

    @Test
    @Story("Проверка плейсхолдеров полей ввода (ДЗ 2.10)")
    @Description("Проверяет динамическое изменение текстов-плейсхолдеров для всех четырех видов услуг (Связь, Интернет, Рассрочка, Задолженность).")
    @Severity(SeverityLevel.NORMAL)
    void testPlaceholdersForEachService() throws InterruptedException {
        // Проверка для Услуг связи
        Allure.step("Проверка плейсхолдеров для вкладки 'Услуги связи'");
        assertEquals("Номер телефона", mtsPage.getFirstFieldPlaceholder());
        assertEquals("Сумма", mtsPage.getSumFieldPlaceholder());
        assertEquals("E-mail для отправки чека", mtsPage.getEmailFieldPlaceholder());

        // Проверка для Интернета
        mtsPage.selectService("Интернет");
        Thread.sleep(500);
        Allure.step("Проверка плейсхолдеров для вкладки 'Домашний интернет'");
        assertEquals("Номер абонента", mtsPage.getFirstFieldPlaceholder());
        assertEquals("Сумма", mtsPage.getSumFieldPlaceholder());
        assertEquals("E-mail для отправки чека", mtsPage.getEmailFieldPlaceholder());

        // Проверка для Рассрочки
        mtsPage.selectService("Рассрочка");
        Thread.sleep(500);
        Allure.step("Проверка плейсхолдеров для вкладки 'Рассрочка'");
        assertEquals("Номер счета на 44", mtsPage.getFirstFieldPlaceholder());
        assertEquals("Сумма", mtsPage.getSumFieldPlaceholder());
        assertEquals("E-mail для отправки чека", mtsPage.getEmailFieldPlaceholder());

        // Проверка для Задолженности
        mtsPage.selectService("Задолженность");
        Thread.sleep(500);
        Allure.step("Проверка плейсхолдеров для вкладки 'Задолженность'");
        assertEquals("Номер счета на 2073", mtsPage.getFirstFieldPlaceholder());
        assertEquals("Сумма", mtsPage.getSumFieldPlaceholder());
        assertEquals("E-mail для отправки чека", mtsPage.getEmailFieldPlaceholder());
    }

    @Test
    @Story("Валидация платежной формы внутри iframe (ДЗ 2.10)")
    @Description("Заполняет форму, переходит во фрейм платежного шлюза bePaid и валидирует переданные данные (сумму, номер телефона, названия полей карты и логотипы).")
    @Severity(SeverityLevel.BLOCKER)
    void testPaymentFormVerification() {
        mtsPage.fillForm("297777777", "10");
        mtsPage.clickSubmit();

        mtsPage.switchToPaymentFrame();

        Allure.step("Проверка соответствия сумм и телефона в платежном окне");
        assertTrue(mtsPage.getPaymentSumText().contains("10.00"), "Сумма на странице оплаты не совпадает");
        assertTrue(mtsPage.getPaymentPhoneText().contains("297777777"), "Номер телефона на странице оплаты не совпадает");
        assertTrue(mtsPage.getPaymentButtonText().contains("10.00"), "Сумма на кнопке оплаты не совпадает");

        Allure.step("Проверка текстовых подписей полей банковской карты");
        assertEquals("Номер карты", mtsPage.getCardNumberLabelText());
        assertEquals("Срок действия", mtsPage.getCardExpDateLabelText());
        assertEquals("CVC", mtsPage.getCardCvcLabelText());
        assertEquals("Имя и фамилия на карте", mtsPage.getCardHolderLabelText());

        Allure.step("Проверка отображения платежных иконок внутри iframe");
        List<WebElement> bankLogos = mtsPage.getFramePaymentLogos();
        assertFalse(bankLogos.isEmpty(), "Иконки платежных систем в окне оплаты не найдены");
        for (WebElement logo : bankLogos) {
            assertTrue(logo.isDisplayed(), "Одна из иконок платежных систем в окне оплаты не отображается");
        }
    }

    @AfterEach
    @Step("Завершение работы: Закрытие сессии браузера")
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
