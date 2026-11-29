package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Erin.model.BookLaunchEvent;
import com.cse213project.bookfair.Erin.util.FileHelper;
import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class AssignGuestsController {

    @FXML private ComboBox<BookLaunchEvent> eventComboBox;
    @FXML private TextField chiefGuestField;
    @FXML private TextField speakerField;
    @FXML private TextArea summaryTextArea;

    private ArrayList<BookLaunchEvent> eventList;
    private final String FILE_NAME = "ErinEvents.bin";

    @FXML
    public void initialize() {
        eventList = FileHelper.loadListFromFile(FILE_NAME);
        eventComboBox.setItems(FXCollections.observableArrayList(eventList));
        updateSummary();
    }

    @FXML
    public void handleAssignGuests(ActionEvent event) {
        BookLaunchEvent selected = eventComboBox.getValue();
        if (selected == null || chiefGuestField.getText().isEmpty()) {
            summaryTextArea.setText("Please select an event and enter a Chief Guest.");
            return;
        }

        selected.setChiefGuest(chiefGuestField.getText());
        selected.setSpeakers(speakerField.getText().isEmpty() ? "None" : speakerField.getText());

        FileHelper.saveListToFile(FILE_NAME, eventList);
        chiefGuestField.clear();
        speakerField.clear();
        updateSummary();
    }

    private void updateSummary() {
        StringBuilder sb = new StringBuilder();
        for (BookLaunchEvent e : eventList) {
            sb.append(e.getEventId()).append(" | ").append(e.getTitle())
                    .append("\n   Chief Guest: ").append(e.getChiefGuest())
                    .append(" | Speakers: ").append(e.getSpeakers()).append("\n\n");
        }
        summaryTextArea.setText(sb.toString());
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