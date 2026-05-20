package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CustomerClassPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By classCards = By.cssSelector(".grid > div");
    private By registerBtnOnCard = By.xpath("//button[contains(text(),'Đăng ký')]");
    private By scheduleCheckboxes = By.xpath("//input[@type='checkbox' and not(@ref='selectAllCheckbox')]");
    private By confirmRegisterBtn = By.xpath("//button[contains(text(),'Đăng ký (')]");
    private By registeredStatus = By.xpath("//div[contains(text(),'Bạn đã đăng ký lớp này')]");

    public CustomerClassPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickRegisterOnFirstClass() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(classCards));
        driver.findElements(registerBtnOnCard).get(0).click();
    }

    public void selectFirstAvailableSchedule() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(scheduleCheckboxes));
        List<WebElement> checks = driver.findElements(scheduleCheckboxes);
        if (!checks.isEmpty()) {
            checks.get(0).click();
        }
    }

    public void confirmRegistration() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmRegisterBtn)).click();
    }

    public boolean isRegistrationSuccessful() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(registeredStatus));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
