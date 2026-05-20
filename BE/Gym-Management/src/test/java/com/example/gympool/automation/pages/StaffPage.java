package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StaffPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By addNewBtn = By.linkText("Thêm mới");
    private By searchInput = By.xpath("//input[@placeholder='Tìm kiếm theo tên nhân viên']");
    
    public StaffPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickAddNew() {
        wait.until(ExpectedConditions.elementToBeClickable(addNewBtn)).click();
    }

    public boolean isStaffPresent(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).clear();
        driver.findElement(searchInput).sendKeys(name);
        By row = By.xpath("//td[contains(text(), '" + name + "')]");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(row));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
