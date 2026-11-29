package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import com.cse213project.bookfair.Raquibul.util.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class EventCoordinatorDashboardController {

    @FXML
    public void openOrganizeLaunch(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/organize_book_launch.fxml", "Organize Book Launch Event");
    }

    @FXML
    public void openApproveRequests(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/approve_launch_requests.fxml", "Approve Publisher Launch Requests");
    }

    @FXML
    public void openAssignGuests(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/assign_guests_speakers.fxml", "Assign Guests & Speakers");
    }

    @FXML
    public void openPublishSchedule(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/publish_daily_schedule.fxml", "Publish Daily Event Schedule");
    }

    @FXML
    public void openRequestEquipment(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/request_stage_equipment.fxml", "Request Stage Equipment & Seating");
    }

    @FXML
    public void openRescheduleCancel(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/reschedule_cancel_event.fxml", "Reschedule or Cancel Event");
    }

    @FXML
    public void openMonitorAttendance(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/monitor_event_attendance.fxml", "Monitor Event Attendance");
    }

    @FXML
    public void handleSignOut(ActionEvent event) {
        SessionManager.clearSession();
        SceneSwitcher.switchScene(event, "LoginView.fxml", "Ekushey Boimela Management System - Login");
    }
}