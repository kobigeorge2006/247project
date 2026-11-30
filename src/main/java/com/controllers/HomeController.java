package com.controllers;

import java.io.IOException;

import com.frontend.App;

import javafx.fxml.FXML;


/**
 * Handles navigation actions from the primary view.
 */
public class HomeController {

    @FXML
    private void goToShelters() throws IOException {
        App.setRoot("NearByShelters");
    }

    @FXML
    private void goToVolunteerApplication() throws IOException {
        App.setRoot("volunteerapplication");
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
