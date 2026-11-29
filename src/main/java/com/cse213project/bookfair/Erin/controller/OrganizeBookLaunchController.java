package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Erin.model.BookLaunchEvent;
import com.cse213project.bookfair.Erin.util.FileHelper;
import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class OrganizeBookLaunchController {

    @FXML private TextField eventIdField;
    @FXML private TextField titleField;
    @FXML private ComboBox<String> venueComboBox;
    @FXML private DatePicker datePicker;
    @FXML private TextField timeSlotField;
    @FXML private Label statusLabel;

    @FXML private TableView<BookLaunchEvent> eventsTableView;
    @FXML private TableColumn<BookLaunchEvent, String> colId;
    @FXML private TableColumn<BookLaunchEvent, String> colTitle;
    @FXML private TableColumn<BookLaunchEvent, String> colVenue;
    @FXML private TableColumn<BookLaunchEvent, String> colDate;
    @FXML private TableColumn<BookLaunchEvent, String> colTime;

    private ArrayList<BookLaunchEvent> eventList;
    private final String FILE_NAME = "ErinEvents.bin";

    @FXML
    public void initialize() {
        venueComboBox.setItems(FXCollections.observableArrayList("Mul Mancha (Main Stage)", "Lekhok Bolchi Mancha", "Nazrul Mancha"));

        colId.setCellValueFactory(new PropertyValueFactory<>("eventId"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colVenue.setCellValueFactory(new PropertyValueFactory<>("venue"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("timeSlot"));

        eventList = FileHelper.loadListFromFile(FILE_NAME);
        eventsTableView.setItems(FXCollections.observableArrayList(eventList));
    }

    @FXML
    public void handleSaveEvent(ActionEvent event) {
        if (eventIdField.getText().isEmpty() || titleField.getText().isEmpty() || venueComboBox.getValue() == null || datePicker.getValue() == null || timeSlotField.getText().isEmpty()) {
            statusLabel.setText("Please fill in all fields!");
            return;
        }

        BookLaunchEvent newEvent = new BookLaunchEvent(
                eventIdField.getText(),
                titleField.getText(),
                venueComboBox.getValue(),
                datePicker.getValue().toString(),
                timeSlotField.getText()
        );

        eventList.add(newEvent);
        FileHelper.saveListToFile(FILE_NAME, eventList);
        eventsTableView.setItems(FXCollections.observableArrayList(eventList));

        statusLabel.setText("Event saved successfully!");
        eventIdField.clear();
        titleField.clear();
        timeSlotField.clear();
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