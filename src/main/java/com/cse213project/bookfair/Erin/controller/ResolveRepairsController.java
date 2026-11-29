package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Erin.model.StallDamageReport;
import com.cse213project.bookfair.Erin.util.FileHelper;
import com.cse213project.bookfair.Raquibul.util.SceneSwitcher;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class ResolveRepairsController {

    @FXML private TableView<StallDamageReport> repairsTableView;
    @FXML private TableColumn<StallDamageReport, String> colReportId;
    @FXML private TableColumn<StallDamageReport, String> colStallNo;
    @FXML private TableColumn<StallDamageReport, String> colIssue;
    @FXML private TableColumn<StallDamageReport, String> colSeverity;
    @FXML private TableColumn<StallDamageReport, String> colStatus;
    @FXML private Label statusLabel;

    private ArrayList<StallDamageReport> damageList;
    private final String FILE_NAME = "StallDamages.bin";

    @FXML
    public void initialize() {
        colReportId.setCellValueFactory(new PropertyValueFactory<>("reportId"));
        colStallNo.setCellValueFactory(new PropertyValueFactory<>("stallNo"));
        colIssue.setCellValueFactory(new PropertyValueFactory<>("issue"));
        colSeverity.setCellValueFactory(new PropertyValueFactory<>("severity"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        damageList = FileHelper.loadListFromFile(FILE_NAME);
        if (damageList.isEmpty()) {
            damageList.add(new StallDamageReport("DMG-01", "Stall-12", "Loose Electrical Socket", "High", "Pending"));
            damageList.add(new StallDamageReport("DMG-02", "Stall-45", "Leaking Tin Roof", "Medium", "Pending"));
            FileHelper.saveListToFile(FILE_NAME, damageList);
        }

        repairsTableView.setItems(FXCollections.observableArrayList(damageList));
    }

    @FXML
    public void handleMarkResolved(ActionEvent event) {
        StallDamageReport selected = repairsTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Select a repair request first.");
            return;
        }
        selected.setStatus("Resolved");
        FileHelper.saveListToFile(FILE_NAME, damageList);
        repairsTableView.refresh();
        statusLabel.setText("Marked " + selected.getReportId() + " as Resolved!");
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