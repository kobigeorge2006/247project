package com.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

import com.frontend.App;
import com.location.Address;
import com.model.data.DataWriter;
import com.model.requests.AidCategory;
import com.model.requests.AssistanceRequest;
import com.model.requests.RequestStatus;
import com.model.requests.Severity;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Handles assistance request submission.
 */
public class AssistanceRequestController {

    @FXML
    private ComboBox<String> aidCategory;

    @FXML
    private ComboBox<String> severity;

    @FXML
    private TextField address;

    @FXML
    private TextField helpLocation;

    @FXML
    private CheckBox hasPet;

    @FXML
    private TextArea message;

    @FXML
    private TextField contactInfo;

    @FXML
    private Label formStatus;

    @FXML
    private void navigate(ActionEvent event) throws IOException {
        Node source = (Node) event.getSource();
        String destination = (String) source.getUserData();

        switch (destination) {
            case "Home" -> App.setRoot("home");
            case "Nearby shelters" -> App.setRoot("NearByShelters");
            case "Storm updates" -> App.setRoot("stormupdates");
            case "Browse requests", "My requests" -> App.setRoot("requests");
            case "Volunteer application" ->
                    App.setRoot("volunteerapplication");
            case "Sign in" -> App.setRoot("login");
            default -> throw new IllegalArgumentException(
                    "Unknown relief screen: " + destination);
        }
    }

    @FXML
    private void submitRequest() {
        String requestAddress = address.getText().trim();
        String requestLocation = helpLocation.getText().trim();
        String requestMessage = message.getText().trim();
        String requestContact = contactInfo.getText().trim();
        String selectedCategory = aidCategory.getValue();
        String selectedSeverity = severity.getValue();

        if (selectedCategory == null || selectedSeverity == null
                || requestAddress.isEmpty() || requestLocation.isEmpty()
                || requestMessage.isEmpty() || requestContact.isEmpty()) {
            showStatus("Complete all fields before submitting.");
            return;
        }

        AssistanceRequest request = new AssistanceRequest(
                UUID.randomUUID(),
                requestContact,
                parseAddress(requestAddress),
                AidCategory.valueOf(selectedCategory),
                Severity.valueOf(selectedSeverity),
                RequestStatus.SUBMITTED,
                requestMessage,
                parseAddress(requestLocation),
                hasPet.isSelected());

        try {
            FXMLLoader loader = App.createFXMLLoader(
                    "/com/fxml/assistancerequestsubmitted.fxml");
            Parent confirmation = loader.load();
            AssistanceRequestSubmittedController controller =
                    loader.getController();
            controller.setRequest(request);

            ArrayList<AssistanceRequest> requests = new ArrayList<>();
            requests.add(request);
            DataWriter.saveRequests(requests);
            App.setRoot(confirmation);
        } catch (IOException | IllegalStateException exception) {
            System.err.println("Unable to submit assistance request: "
                    + exception.getMessage());
            showStatus("Unable to submit your request. Please try again.");
        }
    }

    private Address parseAddress(String value) {
        String[] parts = value.split("\\s*,\\s*", 3);
        if (parts.length == 1) {
            return new Address(parts[0], "", "", "");
        }
        if (parts.length == 2) {
            return new Address(parts[0], parts[1], "", "");
        }

        String[] stateAndZip = parts[2].trim().split("\\s+", 2);
        String state = stateAndZip[0];
        String zip = stateAndZip.length > 1 ? stateAndZip[1] : "";
        return new Address(parts[0], parts[1], state, zip);
    }

    private void showStatus(String text) {
        formStatus.setText(text);
        formStatus.setStyle("-fx-text-fill: #B42318;");
    }
}
