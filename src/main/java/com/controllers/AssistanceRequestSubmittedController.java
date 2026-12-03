package com.controllers;

import java.io.IOException;

import com.frontend.App;
import com.location.Address;
import com.model.requests.AssistanceRequest;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Displays details for a successfully submitted assistance request.
 */
public class AssistanceRequestSubmittedController {

    @FXML
    private Label requestIdLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Label requestSummaryLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private Label addressLabel;

    @FXML
    private Label locationLabel;

    @FXML
    private Label contactInfoLabel;

    @FXML
    private Label assignedVolunteerLabel;

    @FXML
    private Label messagesLabel;

    public void setRequest(AssistanceRequest request) {
        requestIdLabel.setText("Request ID: " + request.getId());
        statusLabel.setText("Status: " + request.getStatus());
        requestSummaryLabel.setText(String.format(
                "Category: %s • Severity: %s • Has pet: %s",
                request.getAidCategory(),
                request.getSeverity(),
                request.getHasPet() ? "Yes" : "No"));
        messageLabel.setText("Message: " + request.getMessage());
        addressLabel.setText("Address: " + formatAddress(request.getAddress()));
        locationLabel.setText(
                "Location: " + formatAddress(request.getLocation()));
        contactInfoLabel.setText("Contact: " + request.getContactInfo());
        assignedVolunteerLabel.setText("Assigned volunteer: Not assigned");
        messagesLabel.setText("Messages: No messages yet.");
    }

    @FXML
    private void goHome() throws IOException {
        App.setRoot("home");
    }

    @FXML
    private void goToShelters() throws IOException {
        App.setRoot("NearByShelters");
    }

    private String formatAddress(Address address) {
        StringBuilder formatted = new StringBuilder();
        appendAddressPart(formatted, address.getStreet());
        appendAddressPart(formatted, address.getCity());

        String stateAndZip = String.join(" ",
                address.getState() == null ? "" : address.getState().trim(),
                address.getZip() == null ? "" : address.getZip().trim())
                .trim();
        appendAddressPart(formatted, stateAndZip);
        return formatted.toString();
    }

    private void appendAddressPart(StringBuilder formatted, String part) {
        if (part != null && !part.isBlank()) {
            if (formatted.length() > 0) {
                formatted.append(", ");
            }
            formatted.append(part.trim());
        }
    }
}
