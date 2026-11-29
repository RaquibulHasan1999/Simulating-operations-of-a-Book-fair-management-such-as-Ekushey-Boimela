package com.cse213project.bookfair.Erin.controller;

import com.cse213project.bookfair.Erin.model.LaunchRequest;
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

public class ApproveLaunchRequestsController {

    @FXML private TableView<LaunchRequest> requestsTableView;
    @FXML private TableColumn<LaunchRequest, String> colReqId;
    @FXML private TableColumn<LaunchRequest, String> colPublisher;
    @FXML private TableColumn<LaunchRequest, String> colBookName;
    @FXML private TableColumn<LaunchRequest, String> colPreferredDate;
    @FXML private TableColumn<LaunchRequest, String> colStatus;
    @FXML private Label statusLabel;

    private ArrayList<LaunchRequest> requestList;
    private final String FILE_NAME = "LaunchRequests.bin";

    @FXML
    public void initialize() {
        colReqId.setCellValueFactory(new PropertyValueFactory<>("requestId"));
        colPublisher.setCellValueFactory(new PropertyValueFactory<>("publisherName"));
        colBookName.setCellValueFactory(new PropertyValueFactory<>("bookName"));
        colPreferredDate.setCellValueFactory(new PropertyValueFactory<>("preferredDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        requestList = FileHelper.loadListFromFile(FILE_NAME);
        if (requestList.isEmpty()) {
            requestList.add(new LaunchRequest("REQ-01", "Anyaprokash", "Himu Somogro", "2026-02-14", "Pending"));
            requestList.add(new LaunchRequest("REQ-02", "Prothoma", "Bangladesher Itihash", "2026-02-15", "Pending"));
            requestList.add(new LaunchRequest("REQ-03", "Somoy Prokashon", "Megh Boleche Jabo Jabo", "2026-02-16", "Pending"));
            FileHelper.saveListToFile(FILE_NAME, requestList);
        }

        requestsTableView.setItems(FXCollections.observableArrayList(requestList));
    }

    @FXML
    public void handleApprove(ActionEvent event) {
        LaunchRequest selected = requestsTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Select a request first.");
            return;
        }
        selected.setStatus("Approved");
        FileHelper.saveListToFile(FILE_NAME, requestList);
        requestsTableView.refresh();
        statusLabel.setText("Approved: " + selected.getBookName());
    }

    @FXML
    public void handleReject(ActionEvent event) {
        LaunchRequest selected = requestsTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Select a request first.");
            return;
        }
        selected.setStatus("Rejected");
        FileHelper.saveListToFile(FILE_NAME, requestList);
        requestsTableView.refresh();
        statusLabel.setText("Rejected: " + selected.getBookName());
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