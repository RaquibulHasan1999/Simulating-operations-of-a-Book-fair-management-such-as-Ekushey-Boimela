package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MonitorPowerGridController {
    @FXML private Label demoStatusLabel;

    @FXML
    public void handleSwitchBackupDemo(ActionEvent event) {
        demoStatusLabel.setText("Load balanced across Zone C transformers!");
    }

    @FXML
    public void handleBack(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/maintenance_officer_dashboard.fxml", "Maintenance Officer Dashboard");
    }

    @FXML
    public void handleSignOut(ActionEvent event) {
        SceneSwitcher.switchScene(event, "LoginView.fxml", "Login");
    }
}