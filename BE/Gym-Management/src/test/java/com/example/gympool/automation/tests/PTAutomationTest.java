package com.example.gympool.automation.tests;

import com.example.gympool.automation.pages.LoginPage;
import com.example.gympool.automation.pages.PTHeaderPage;
import com.example.gympool.automation.pages.PTSessionsPage;
import com.example.gympool.automation.utils.DatabaseUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class PTAutomationTest extends BaseTest {

    @Test
    public void testPTViewSessionsAndVerifyDB() {
        test = extent.createTest("PT - View Sessions Test");
        LoginPage loginPage = new LoginPage(driver);
        PTHeaderPage header = new PTHeaderPage(driver);
        PTSessionsPage sessionsPage = new PTSessionsPage(driver);

        test.info("Logging in as PT");
        loginPage.login("pt@gmail.com", "123456");

        test.info("Navigating to PT Sessions");
        header.goToSessions();

        test.info("Filtering sessions by month");
        sessionsPage.filterByMonth(4); // April

        test.info("Verifying session existence in UI and DB");
        // We just check if the list is displayed
        Assert.assertFalse(sessionsPage.getSessions().isEmpty(), "No sessions found in UI for PT");

        // JDBC Verification: Check if PT has appointments in the DB
        List<Map<String, Object>> dbSessions = DatabaseUtils.executeQuery(
            "SELECT a.id FROM appointment a " +
            "JOIN pt_package_issued ppi ON a.pt_package_issued_id = ppi.id " +
            "JOIN users u ON ppi.pt_id = u.id " +
            "WHERE u.email = 'pt@gmail.com'"
        );
        Assert.assertFalse(dbSessions.isEmpty(), "No appointments found in database for PT");
        
        test.pass("PT session viewing flow verified via UI and Database");
    }
}
