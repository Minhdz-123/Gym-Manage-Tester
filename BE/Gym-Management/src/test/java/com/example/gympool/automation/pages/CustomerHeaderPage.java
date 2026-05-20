package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CustomerHeaderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By membershipLink = By.linkText("HỘI VIÊN");
    private By classLink = By.linkText("LỚP HỌC");
    private By calendarLink = By.linkText("LỊCH");
    private By billLink = By.linkText("HOÁ ĐƠN");
    private By workoutBtn = By.xpath("//button[contains(.,'Tập luyện')]");

    public CustomerHeaderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void goToMembership() {
        wait.until(ExpectedConditions.elementToBeClickable(membershipLink)).click();
    }

    public void goToClasses() {
        wait.until(ExpectedConditions.elementToBeClickable(classLink)).click();
    }

    public void goToBillHistory() {
        wait.until(ExpectedConditions.elementToBeClickable(billLink)).click();
    }
}
