package com.example.gympool.automation.tests;

import com.example.gympool.automation.pages.LoginPage;
import com.example.gympool.automation.pages.TeacherHeaderPage;
import com.example.gympool.automation.pages.TeacherAttendancePage;
import com.example.gympool.automation.utils.DatabaseUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class TeacherAutomationTest extends BaseTest {

    @Test
    public void testTeacherAttendanceAndVerifyDB() {
        test = extent.createTest("Teacher - Attendance Test");
        LoginPage loginPage = new LoginPage(driver);
        TeacherHeaderPage header = new TeacherHeaderPage(driver);
        TeacherAttendancePage attendancePage = new TeacherAttendancePage(driver);

        test.info("Logging in as Teacher");
        loginPage.login("teacher@gmail.com", "123456");

        test.info("Navigating to Attendance");
        header.goToAttendance();

        test.info("Selecting class session and marking attendance");
        attendancePage.selectFirstSession();
        
        // Note: startSession might only be needed if the session status is OPEN
        // For testing, we assume we can mark someone present if the session is RUNNING
        try {
            attendancePage.startSession();
            test.info("Session started");
        } catch (Exception e) {
            test.info("Session may already be started or currently running");
        }
        
        attendancePage.markFirstStudentPresent();

        test.info("Verifying Attendance Record in Database");
        // Check for the latest attendance record created by this teacher
        List<Map<String, Object>> records = DatabaseUtils.executeQuery(
            "SELECT * FROM class_attendance ca " +
            "JOIN users u ON ca.checked_in_by_id = u.id " +
            "WHERE u.email = 'teacher@gmail.com' " +
            "ORDER BY ca.checked_in_at DESC LIMIT 1"
        );

        Assert.assertFalse(records.isEmpty(), "Attendance record not found in database");
        Assert.assertEquals(records.get(0).get("status").toString(), "PRESENT", "DB Attendance Status mismatch");
        
        test.pass("Teacher attendance flow verified via UI and Database");
    }
}
