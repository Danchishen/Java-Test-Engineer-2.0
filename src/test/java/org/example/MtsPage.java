package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MtsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By paymentIframe = By.cssSelector("iframe.payment-widget-iframe");
    private final By cookieButton = By.id("cookie-agree");
    private final By blockTitle = By.cssSelector(".pay__wrapper h2");
    private final By paymentLogos = By.cssSelector(".pay__partners img");
    private final By moreInfoLink = By.linkText("Подробнее о сервисе");
    private final By phoneField = By.id("connection-phone");
    private final By sumField = By.id("connection-sum");
    private final By submitButton = By.xpath("//button[contains(text(),'Продолжить')]");
    private final By selectMenuHeader = By.cssSelector("button.select__header");
    private final By optionCommunication = By.xpath("//p[text()='Услуги связи']");
    private final By optionInternet      = By.xpath("//p[text()='Домашний интернет']");
    private final By optionInstallment   = By.xpath("//p[text()='Рассрочка']");
    private final By optionDebt          = By.xpath("//p[text()='Задолженность']");
    private final By activeFirstField = By.cssSelector(".pay-form.opened input.phone, .pay-form.opened input.score");
    private final By activeSumField = By.cssSelector(".pay-form.opened input.total_rub");
    private final By activeEmailField = By.cssSelector(".pay-form.opened input.email");
    private final By paymentSumTitle = By.cssSelector(".pay-description__cost span");
    private final By paymentPhoneTitle = By.cssSelector(".pay-description__text span");
    private final By paymentButtonText = By.cssSelector("button.colored span");
    private final By allFormLabels = By.cssSelector("app-input label, .app-input label, label");
    private final By framePaymentLogos = By.cssSelector(".cards-brands img, .card-page__card img");

    public MtsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void closeCookieIfExists() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement button = shortWait.until(ExpectedConditions.elementToBeClickable(cookieButton));
            button.click();
            System.out.println("Плашка Cookie успешно закрыта.");
        } catch (Exception e) {
            System.out.println("Плашка Cookie не появилась в этот раз.");
        }
    }

    public String getBlockTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(blockTitle)).getText();
    }


    public List<WebElement> getPaymentLogos() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(paymentLogos));
    }

    public void clickMoreInfoLink() {
        wait.until(ExpectedConditions.elementToBeClickable(moreInfoLink)).click();
    }

    public void fillForm(String phone, String sum) {
        wait.until(ExpectedConditions.elementToBeClickable(phoneField)).sendKeys(phone);
        wait.until(ExpectedConditions.elementToBeClickable(sumField)).sendKeys(sum);
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public void selectService(String serviceName) {
        wait.until(ExpectedConditions.elementToBeClickable(selectMenuHeader)).click();

        By targetOption;
        switch (serviceName) {
            case "Интернет":
                targetOption = optionInternet;
                break;
            case "Рассрочка":
                targetOption = optionInstallment;
                break;
            case "Задолженность":
                targetOption = optionDebt;
                break;
            default:
                targetOption = optionCommunication;
        }

        wait.until(ExpectedConditions.elementToBeClickable(targetOption)).click();
    }

    public String getFirstFieldPlaceholder() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeFirstField)).getAttribute("placeholder");
    }

    public String getSumFieldPlaceholder() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeSumField)).getAttribute("placeholder");
    }

    public String getEmailFieldPlaceholder() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeEmailField)).getAttribute("placeholder");
    }

    public String getPaymentSumText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(paymentSumTitle)).getText();
    }

    public String getPaymentPhoneText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(paymentPhoneTitle)).getText();
    }

    public String getPaymentButtonText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(paymentButtonText)).getText();
    }

    public void switchToPaymentFrame() {
        WebElement frame = wait.until(ExpectedConditions.presenceOfElementLocated(paymentIframe));
        driver.switchTo().frame(frame);
        System.out.println("Успешно переключились внутрь фрейма оплаты bePaid.");
    }

    public String getCardNumberLabelText() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allFormLabels)).get(0).getText();
    }

    public String getCardExpDateLabelText() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allFormLabels)).get(1).getText();
    }

    public String getCardCvcLabelText() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allFormLabels)).get(2).getText();
    }

    public String getCardHolderLabelText() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allFormLabels)).get(3).getText();
    }

    public List<WebElement> getFramePaymentLogos() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(framePaymentLogos));
    }

}