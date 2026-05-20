package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TeacherAttendancePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By sessionCards = By.xpath("//div[contains(@class, 'grid gap-2 sm:gap-3')]/div");
    private By startSessionBtn = By.xpath("//button[contains(text(),'Bắt đầu buổi học')]");
    private By studentRows = By.xpath("//div[contains(@class, 'p-2 sm:p-4 border-2 rounded-lg')]");
    private By checkBtn = By.xpath(".//button[contains(@class, 'bg-gray-200 text-gray-700 hover:bg-green-100')]");
    private By confirmSweetAlert = By.xpath("//button[text()='Bắt đầu!']");

    public TeacherAttendancePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectFirstSession() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(sessionCards));
        driver.findElements(sessionCards).get(0).click();
    }

    public void startSession() {
        wait.until(ExpectedConditions.elementToBeClickable(startSessionBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmSweetAlert)).click();
    }

    public void markFirstStudentPresent() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(studentRows));
        WebElement firstStudent = driver.findElements(studentRows).get(0);
        firstStudent.findElement(checkBtn).click();
    }
}
