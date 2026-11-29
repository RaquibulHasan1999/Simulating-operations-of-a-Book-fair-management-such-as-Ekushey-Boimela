package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class RequestEquipmentController {
    @FXML private Label demoStatusLabel;

    @FXML
    public void handleSubmitDemo(ActionEvent event) {
        demoStatusLabel.setText("Logistics request sent to Stage Crew!");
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