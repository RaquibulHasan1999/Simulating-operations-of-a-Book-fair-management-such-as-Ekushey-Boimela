package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class RescheduleCancelController {
    @FXML private Label demoStatusLabel;

    @FXML
    public void handleRescheduleDemo(ActionEvent event) {
        demoStatusLabel.setText("Event rescheduled and speakers notified.");
    }

    @FXML
    public void handleCancelDemo(ActionEvent event) {
        demoStatusLabel.setText("Event status marked as CANCELLED.");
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