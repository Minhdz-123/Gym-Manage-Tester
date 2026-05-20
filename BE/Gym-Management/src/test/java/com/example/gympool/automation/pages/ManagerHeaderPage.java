package com.example.gympool.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ManagerHeaderPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    // Locators
    private By staffLink = By.cssSelector("a[href='/manager/staff']");
    private By customerLink = By.cssSelector("a[href='/manager/customer']");
    
    // Menu toggle buttons (by position in nav)
    private By productBtn = By.xpath("(//nav//button)[1]");
    private By productListLink = By.cssSelector("a[href='/manager/product/list']");
    
    private By contentBtn = By.xpath("(//nav//button)[2]");
    private By couponLink = By.cssSelector("a[href='/manager/coupon']");
    
    private By classBtn = By.xpath("(//nav//button)[3]");
    private By roomLink = By.cssSelector("a[href='/manager/room']");
    private By classListLink = By.cssSelector("a[href='/manager/class']");

    public ManagerHeaderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    public void goToStaff() {
        wait.until(ExpectedConditions.elementToBeClickable(staffLink)).click();
    }

    public void goToCustomer() {
        wait.until(ExpectedConditions.elementToBeClickable(customerLink)).click();
    }

    public void goToProductList() {
        actions.moveToElement(driver.findElement(productBtn)).perform();
        wait.until(ExpectedConditions.elementToBeClickable(productListLink)).click();
    }

    public void goToCoupons() {
        actions.moveToElement(driver.findElement(contentBtn)).perform();
        wait.until(ExpectedConditions.elementToBeClickable(couponLink)).click();
    }

    public void goToRooms() {
        actions.moveToElement(driver.findElement(classBtn)).perform();
        wait.until(ExpectedConditions.elementToBeClickable(roomLink)).click();
    }
}
