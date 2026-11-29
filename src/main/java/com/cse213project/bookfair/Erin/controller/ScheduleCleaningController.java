package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class ScheduleCleaningController {
    @FXML private Label demoStatusLabel;
    @FXML private ListView<String> cleaningListView;

    @FXML
    public void initialize() {
        cleaningListView.setItems(FXCollections.observableArrayList(
                "02:00 PM - Food Court Waste Collection (Team Alpha)",
                "05:30 PM - Suhrawardy Main Walkway Sweeping (Team Beta)",
                "09:15 PM - Full Ground Sanitation & Bin Disposal (All Teams)"
        ));
    }

    @FXML
    public void handleDispatchDemo(ActionEvent event) {
        demoStatusLabel.setText("Sanitation team dispatched!");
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