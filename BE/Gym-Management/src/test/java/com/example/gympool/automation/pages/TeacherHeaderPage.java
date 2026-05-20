package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TeacherHeaderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By registerClassLink = By.linkText("ĐĂNG KÝ DẠY");
    private By classesLink = By.linkText("LỚP HỌC");
    private By calendarLink = By.linkText("LỊCH TRÌNH");
    private By attendanceLink = By.linkText("ĐIỂM DANH");

    public TeacherHeaderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void goToRegisterClass() {
        wait.until(ExpectedConditions.elementToBeClickable(registerClassLink)).click();
    }

    public void goToClasses() {
        wait.until(ExpectedConditions.elementToBeClickable(classesLink)).click();
    }

    public void goToAttendance() {
        wait.until(ExpectedConditions.elementToBeClickable(attendanceLink)).click();
    }
}
