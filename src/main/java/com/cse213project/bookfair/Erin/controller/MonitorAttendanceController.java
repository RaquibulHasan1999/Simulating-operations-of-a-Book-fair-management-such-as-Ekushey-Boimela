package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MonitorAttendanceController {
    @FXML private Label demoStatusLabel;

    @FXML
    public void handleRefreshDemo(ActionEvent event) {
        demoStatusLabel.setText("Live crowd sensor data refreshed.");
    }

    @FXML
    public void handleBack(ActionEvent event) {
        SceneSwitcher.switchScene(event, "/com/cse213project/bookfair/Erin/event_coordinator_dashboard.fxml", "Event Coordinator Dashboard");
    }

    @FXML
    public void handleSignOut(ActionEvent event) {
        SceneSwitcher.switchScene(event, "/com/cse213project/bookfair/Raquibul/LoginView.fxml", "Login");
    }
}