package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class MaintenanceDashboardController {

    @FXML
    public void openLogDamage(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/log_stall_damage.fxml", "Log Stall Damage");
    }

    @FXML
    public void openResolveRepairs(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/resolve_repairs.fxml", "Resolve Stall Repairs");
    }

    @FXML
    public void openAssignShifts(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/assign_duty_shifts.fxml", "Assign Duty Shifts");
    }

    @FXML
    public void openPowerGrid(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/monitor_power_grid.fxml", "Monitor Power Grid");
    }

    @FXML
    public void openScheduleCleaning(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/schedule_cleaning.fxml", "Schedule Cleaning");
    }

    @FXML
    public void openWashroomStatus(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/washroom_status.fxml", "Washroom Status");
    }

    @FXML
    public void openEmergencyInventory(ActionEvent event) {
        SceneSwitcher.switchScene(event, "../Erin/emergency_inventory.fxml", "Emergency Inventory");
    }

    @FXML
    public void handleSignOut(ActionEvent event) {
        SceneSwitcher.switchScene(event, "LoginView.fxml", "Ekushey Boimela Management System - Login");
    }
}