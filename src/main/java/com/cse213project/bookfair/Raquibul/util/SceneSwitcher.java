package com.cse213project.bookfair.Raquibul.util;

import com.cse213project.bookfair.EkusheyBoimelaApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URI;

public class SceneSwitcher {

    public static void switchScene(ActionEvent event, String fxmlFile, String title) {
        try {
            String normalizedPath = URI.create("/com/cse213project/bookfair/Raquibul/" + fxmlFile).normalize().toString();
            FXMLLoader loader = new FXMLLoader(EkusheyBoimelaApplication.class.getResource(normalizedPath));
            Scene nextScene = new Scene(loader.load());
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            currentStage.setTitle(title);
            currentStage.setScene(nextScene);
            currentStage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Navigation Error", "Could not load view: " + fxmlFile);
        }
    }

    public static void showAlert(Alert.AlertType type, String title, String content) {
        Alert a = new Alert(type);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.showAndWait();
    }
}