package com.example.gympool.automation.tests;

import com.example.gympool.automation.pages.AddCouponPage;
import com.example.gympool.automation.pages.CouponPage;
import com.example.gympool.automation.pages.LoginPage;
import com.example.gympool.automation.pages.ManagerHeaderPage;
import com.example.gympool.automation.pages.StaffPage;
import com.example.gympool.automation.pages.AddStaffPage;
import com.example.gympool.automation.utils.DatabaseUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class ManagerAutomationTest extends BaseTest {

    @Test
    public void testCreateCouponAndVerifyDB() {
        test = extent.createTest("Manager - Create Coupon Test");
        LoginPage loginPage = new LoginPage(driver);
        ManagerHeaderPage header = new ManagerHeaderPage(driver);
        CouponPage couponPage = new CouponPage(driver);
        AddCouponPage addCouponPage = new AddCouponPage(driver);

        // Pre-condition: Login as Manager
        test.info("Logging in as Manager");
        loginPage.login("manager@gmail.com", "123456"); 
        
        // Navigation
        test.info("Navigating to Coupon Management");
        header.goToCoupons();
        
        // Action: Create Coupon
        String couponCode = "AUTO_" + System.currentTimeMillis();
        test.info("Creating coupon with code: " + couponCode);
        couponPage.clickCreateCoupon();
        addCouponPage.fillCouponForm(couponCode, "PERCENTAGE", "20", "01-01-2025", "01-01-2026", "5", "Basic");
        addCouponPage.submitForm();
        
        // UI Verification
        test.info("Verifying coupon appearance in UI");
        Assert.assertTrue(couponPage.isCouponPresent(couponCode), "Coupon not found in list after creation");
        
        // JDBC Verification
        test.info("Verifying coupon in Database");
        List<Map<String, Object>> dbResults = DatabaseUtils.executeQuery(
            "SELECT * FROM coupons WHERE code = '" + couponCode + "'"
        );
        Assert.assertFalse(dbResults.isEmpty(), "Coupon not found in database");
        Assert.assertEquals(dbResults.get(0).get("discount_value").toString(), "20", "DB Discount Value mismatch");
        
        // Cleanup (Rollback)
        test.info("Cleaning up test data from Database");
        DatabaseUtils.deleteRecord("coupons", "code = '" + couponCode + "'");
        
        test.pass("Manager create coupon flow verified via UI and Database");
    }

    @Test
    public void testCreateStaffAndVerifyDB() {
        test = extent.createTest("Manager - Create Staff Test");
        LoginPage loginPage = new LoginPage(driver);
        ManagerHeaderPage header = new ManagerHeaderPage(driver);
        StaffPage staffPage = new StaffPage(driver);
        AddStaffPage addStaffPage = new AddStaffPage(driver);

        test.info("Logging in as Manager");
        loginPage.login("manager@gmail.com", "123456");

        test.info("Navigating to Staff Management");
        header.goToStaff();

        String staffName = "Tester_" + System.currentTimeMillis();
        String staffEmail = "tester_" + System.currentTimeMillis() + "@gmail.com";
        test.info("Creating staff: " + staffName);
        
        staffPage.clickAddNew();
        addStaffPage.fillStaffForm(staffName, staffEmail, "password123", "0912345678", "1990-01-01", "Male", "RECEPTIONIST");
        addStaffPage.submitForm();

        test.info("Verifying staff appearance in UI");
        Assert.assertTrue(staffPage.isStaffPresent(staffName), "Staff not found in list after creation");

        test.info("Verifying staff in Database");
        List<Map<String, Object>> dbResults = DatabaseUtils.executeQuery(
            "SELECT * FROM users WHERE email = '" + staffEmail + "'"
        );
        Assert.assertFalse(dbResults.isEmpty(), "Staff not found in database");
        Assert.assertEquals(dbResults.get(0).get("full_name").toString(), staffName, "DB Staff Name mismatch");

        test.info("Cleaning up staff from Database");
        DatabaseUtils.deleteRecord("users", "email = '" + staffEmail + "'");

        test.pass("Manager create staff flow verified via UI and Database");
    }
}
