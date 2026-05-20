package com.example.gympool.automation.tests;

import com.example.gympool.automation.pages.LoginPage;
import com.example.gympool.automation.pages.CustomerHeaderPage;
import com.example.gympool.automation.pages.CustomerClassPage;
import com.example.gympool.automation.utils.DatabaseUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class CustomerAutomationTest extends BaseTest {

    @Test
    public void testCustomerClassRegistrationAndVerifyDB() {
        test = extent.createTest("Customer - Class Registration Test");
        LoginPage loginPage = new LoginPage(driver);
        CustomerHeaderPage header = new CustomerHeaderPage(driver);
        CustomerClassPage classPage = new CustomerClassPage(driver);

        test.info("Logging in as Customer");
        loginPage.login("customer@gmail.com", "123456");

        test.info("Navigating to Class Registration");
        header.goToClasses();

        test.info("Registering for a class session");
        classPage.clickRegisterOnFirstClass();
        classPage.selectFirstAvailableSchedule();
        classPage.confirmRegistration();

        Assert.assertTrue(classPage.isRegistrationSuccessful(), "Class registration was not successful in UI");

        test.info("Verifying Registration in Database");
        // Check for the latest registration created by this customer
        List<Map<String, Object>> records = DatabaseUtils.executeQuery(
            "SELECT mr.id, mr.status FROM member_registrations mr " +
            "JOIN users u ON mr.member_id = u.id " +
            "WHERE u.email = 'customer@gmail.com' " +
            "ORDER BY mr.id DESC LIMIT 1"
        );

        Assert.assertFalse(records.isEmpty(), "Registration record not found in database");
        Assert.assertEquals(records.get(0).get("status").toString(), "active", "DB Registration Status mismatch");
        
        test.pass("Customer class registration flow verified via UI and Database");
        
        // Cleanup: Important to keep DB clean
        DatabaseUtils.deleteRecord("member_registrations", "id", records.get(0).get("id").toString());
        test.info("Database cleaned up (registration record deleted)");
    }
}
