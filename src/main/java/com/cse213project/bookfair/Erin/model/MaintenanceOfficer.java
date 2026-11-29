package com.cse213project.bookfair.Erin.model;

import com.cse213project.bookfair.Raquibul.model.User;

public class MaintenanceOfficer extends User {

    public MaintenanceOfficer() {
        this.userID = "";
        this.name = "";
        this.contact = "";
        this.passwordHash = "";
        this.role = "MaintenanceOfficer";
    }

    public MaintenanceOfficer(String userID, String name, String contact, String passwordHash) {
        this.userID = userID;
        this.name = name;
        this.contact = contact;
        this.passwordHash = passwordHash;
        this.role = "MaintenanceOfficer";
    }

    @Override
    public String getDashboardFxml() {
        return "../Erin/maintenance_officer_dashboard.fxml";
    }
}