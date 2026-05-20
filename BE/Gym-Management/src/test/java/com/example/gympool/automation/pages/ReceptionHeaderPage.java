package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ReceptionHeaderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By salesLink = By.linkText("BÁN HÀNG");
    private By memberLink = By.linkText("HỘI VIÊN");
    private By ptRegLink = By.linkText("ĐĂNG KÝ PT");

    public ReceptionHeaderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void goToSales() {
        wait.until(ExpectedConditions.elementToBeClickable(salesLink)).click();
    }

    public void goToMembers() {
        wait.until(ExpectedConditions.elementToBeClickable(memberLink)).click();
    }

    public void goToPtRegistration() {
        wait.until(ExpectedConditions.elementToBeClickable(ptRegLink)).click();
    }
}
