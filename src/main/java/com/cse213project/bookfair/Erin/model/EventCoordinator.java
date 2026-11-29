package com.cse213project.bookfair.Erin.model;

import com.cse213project.bookfair.Raquibul.model.User;

public class EventCoordinator extends User {

    public EventCoordinator() {
        this.userID = "";
        this.name = "";
        this.contact = "";
        this.passwordHash = "";
        this.role = "EventCoordinator";
    }

    public EventCoordinator(String userID, String name, String contact, String passwordHash) {
        this.userID = userID;
        this.name = name;
        this.contact = contact;
        this.passwordHash = passwordHash;
        this.role = "EventCoordinator";
    }

    @Override
    public String getDashboardFxml() {
        return "../Erin/event_coordinator_dashboard.fxml";
    }
}