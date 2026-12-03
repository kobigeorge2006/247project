package com.controllers;

import java.io.IOException;

import com.frontend.App;

import javafx.scene.control.Alert;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;


/**
 * Handles navigation actions from the primary view.
 */
public class HomeController {

    @FXML
    private void goHome() throws IOException {
        App.setRoot("home");
    }

    @FXML
    private void goToAssistanceRequest() throws IOException {
        FXMLLoader loader = App.createFXMLLoader(
                "/com/fxml/assistancerequest.fxml");
        Parent root = loader.load();
        App.setRoot(root);
    }

    @FXML
    private void goToShelters() {
        try {
            App.setRoot("NearByShelters");
        } catch (IOException exception) {
            System.err.println("Unable to open nearby shelters: "
                    + exception.getMessage());
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Shelters unavailable");
            alert.setHeaderText("Unable to open nearby shelters.");
            alert.setContentText(exception.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void goToMap() {
        try {
            App.setRoot("map_view");
        } catch (IOException exception) {
            System.err.println("Unable to open the shelter map: "
                    + exception.getMessage());
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Map unavailable");
            alert.setHeaderText("Unable to open the shelter map.");
            alert.setContentText(exception.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void goToVolunteerApplication() throws IOException {
        FXMLLoader loader = App.createFXMLLoader(
                "/com/fxml/volunteerrequest.fxml");
        Parent root = loader.load();
        App.setRoot(root);
    }

    @FXML
    private void goToRequests() throws IOException {
        App.setRoot("requests");
    }

    @FXML
    private void goToRequestDetails() throws IOException {
        App.setRoot("requestdetails");
    }
}
