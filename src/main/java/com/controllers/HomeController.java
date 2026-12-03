package com.controllers;

import java.io.IOException;

import com.frontend.App;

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
    private void goToShelters() throws IOException {
        App.setRoot("NearByShelters");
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
