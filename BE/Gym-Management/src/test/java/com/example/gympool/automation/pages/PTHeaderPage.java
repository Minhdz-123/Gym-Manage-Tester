package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PTHeaderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By scheduleLink = By.linkText("LỊCH TRÌNH");
    private By sessionsLink = By.linkText("BUỔI TẬP");
    private By workoutBtn = By.xpath("//button[contains(.,'Bài tập')]");
    private By exercisesLink = By.linkText("Bài tập");

    public PTHeaderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void goToSchedule() {
        wait.until(ExpectedConditions.elementToBeClickable(scheduleLink)).click();
    }

    public void goToSessions() {
        wait.until(ExpectedConditions.elementToBeClickable(sessionsLink)).click();
    }
}
