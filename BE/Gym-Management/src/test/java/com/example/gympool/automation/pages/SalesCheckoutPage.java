package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SalesCheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By cashMethodBtn = By.xpath("//button[contains(.,'Tiền mặt')]");
    private By bankingMethodBtn = By.xpath("//button[contains(.,'CK Ngân hàng')]");
    private By confirmCheckoutBtn = By.xpath("//button[contains(text(),'Xác nhận thanh toán')]");
    private By successMessage = By.xpath("//h4[contains(text(),'Thanh toán xong!')]");

    public SalesCheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectCashPayment() {
        wait.until(ExpectedConditions.elementToBeClickable(cashMethodBtn)).click();
    }

    public void clickConfirm() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmCheckoutBtn)).click();
    }

    public boolean isPaymentSuccessful() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
