package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Erin.model.StaffShift;
import com.cse213project.bookfair.Erin.util.FileHelper;
import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class AssignDutyShiftsController {

    @FXML private TextField staffNameField;
    @FXML private ComboBox<String> zoneComboBox;
    @FXML private ComboBox<String> shiftComboBox;
    @FXML private TableView<StaffShift> shiftsTableView;
    @FXML private TableColumn<StaffShift, String> colStaffName;
    @FXML private TableColumn<StaffShift, String> colZone;
    @FXML private TableColumn<StaffShift, String> colShift;

    private ArrayList<StaffShift> shiftList;
    private final String FILE_NAME = "StaffShifts.bin";

    @FXML
    public void initialize() {
        zoneComboBox.setItems(FXCollections.observableArrayList("Zone A (TSC Gate)", "Zone B (Bangla Academy)", "Zone C (Food Court)", "Main Stage Area"));
        shiftComboBox.setItems(FXCollections.observableArrayList("Morning (10 AM - 4 PM)", "Evening (4 PM - 9 PM)", "Night Cleanup (9 PM - 12 AM)"));

        colStaffName.setCellValueFactory(new PropertyValueFactory<>("staffName"));
        colZone.setCellValueFactory(new PropertyValueFactory<>("zone"));
        colShift.setCellValueFactory(new PropertyValueFactory<>("shiftTime"));

        shiftList = FileHelper.loadListFromFile(FILE_NAME);
        shiftsTableView.setItems(FXCollections.observableArrayList(shiftList));
    }

    @FXML
    public void handleAssignShift(ActionEvent event) {
        if (staffNameField.getText().isEmpty() || zoneComboBox.getValue() == null || shiftComboBox.getValue() == null) {
            return;
        }
        StaffShift newShift = new StaffShift(staffNameField.getText(), zoneComboBox.getValue(), shiftComboBox.getValue());
        shiftList.add(newShift);
        FileHelper.saveListToFile(FILE_NAME, shiftList);
        shiftsTableView.setItems(FXCollections.observableArrayList(shiftList));
        staffNameField.clear();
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