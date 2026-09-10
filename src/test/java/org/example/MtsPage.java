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

    private final By cookieButton = By.id("cookie-agree");
    private final By blockTitle = By.cssSelector(".pay__wrapper h2");
    private final By paymentLogos = By.cssSelector(".pay__partners img");
    private final By moreInfoLink = By.linkText("Подробнее о сервисе");
    private final By phoneField = By.id("connection-phone");
    private final By sumField = By.id("connection-sum");
    private final By submitButton = By.xpath("//button[contains(text(),'Продолжить')]");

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
}
