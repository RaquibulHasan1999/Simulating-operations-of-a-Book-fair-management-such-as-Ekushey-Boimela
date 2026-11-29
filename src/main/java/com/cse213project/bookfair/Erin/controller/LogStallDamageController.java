package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Erin.model.StallDamageReport;
import com.cse213project.bookfair.Erin.util.FileHelper;
import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class LogStallDamageController {

    @FXML private TextField reportIdField;
    @FXML private TextField stallNoField;
    @FXML private TextField issueField;
    @FXML private ComboBox<String> severityComboBox;
    @FXML private Label statusLabel;

    @FXML private TableView<StallDamageReport> damageTableView;
    @FXML private TableColumn<StallDamageReport, String> colReportId;
    @FXML private TableColumn<StallDamageReport, String> colStallNo;
    @FXML private TableColumn<StallDamageReport, String> colIssue;
    @FXML private TableColumn<StallDamageReport, String> colSeverity;
    @FXML private TableColumn<StallDamageReport, String> colStatus;

    private ArrayList<StallDamageReport> damageList;
    private final String FILE_NAME = "StallDamages.bin";

    @FXML
    public void initialize() {
        severityComboBox.setItems(FXCollections.observableArrayList("Low", "Medium", "High", "Critical"));

        colReportId.setCellValueFactory(new PropertyValueFactory<>("reportId"));
        colStallNo.setCellValueFactory(new PropertyValueFactory<>("stallNo"));
        colIssue.setCellValueFactory(new PropertyValueFactory<>("issue"));
        colSeverity.setCellValueFactory(new PropertyValueFactory<>("severity"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        damageList = FileHelper.loadListFromFile(FILE_NAME);
        damageTableView.setItems(FXCollections.observableArrayList(damageList));
    }

    @FXML
    public void handleLogReport(ActionEvent event) {
        if (reportIdField.getText().isEmpty() || stallNoField.getText().isEmpty() || issueField.getText().isEmpty() || severityComboBox.getValue() == null) {
            statusLabel.setText("Please fill all fields!");
            return;
        }

        StallDamageReport report = new StallDamageReport(
                reportIdField.getText(),
                stallNoField.getText(),
                issueField.getText(),
                severityComboBox.getValue(),
                "Pending"
        );

        damageList.add(report);
        FileHelper.saveListToFile(FILE_NAME, damageList);
        damageTableView.setItems(FXCollections.observableArrayList(damageList));

        statusLabel.setText("Damage report logged!");
        reportIdField.clear();
        stallNoField.clear();
        issueField.clear();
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