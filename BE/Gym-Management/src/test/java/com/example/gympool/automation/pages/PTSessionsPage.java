package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PTSessionsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By monthSelect = By.xpath("//label[contains(text(),'Chọn tháng')]/following-sibling::select");
    private By statusSelect = By.xpath("//label[contains(text(),'Trạng thái')]/following-sibling::select");
    private By sessionItems = By.xpath("//div[contains(@class, 'divide-y divide-gray-200')]/div");
    private By studentNames = By.xpath(".//h4");

    public PTSessionsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void filterByMonth(int month) {
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(monthSelect))).selectByValue(String.valueOf(month));
    }

    public void filterByStatus(String status) {
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(statusSelect))).selectByValue(status);
    }

    public List<WebElement> getSessions() {
        wait.until(ExpectedConditions.presenceOfElementLocated(sessionItems));
        return driver.findElements(sessionItems);
    }

    public boolean isStudentInList(String name) {
        List<WebElement> sessions = getSessions();
        for (WebElement s : sessions) {
            if (s.findElement(studentNames).getText().contains(name)) {
                return true;
            }
        }
        return false;
    }
}
