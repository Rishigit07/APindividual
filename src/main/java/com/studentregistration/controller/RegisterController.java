package com.studentregistration.controller;

import com.studentregistration.model.Student;
import com.studentregistration.util.DataManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class RegisterController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private ComboBox<String> programComboBox;
    @FXML private ComboBox<String> semesterComboBox;
    @FXML private Button registerButton;
    @FXML private Button backButton;
    @FXML private Label messageLabel;
    
    @FXML
    private void initialize() {
        programComboBox.getItems().addAll(
            "Computer Science", "Information Technology", "Software Engineering",
            "Data Science", "Cybersecurity", "Computer Engineering", "AI (Artificial intelligence)"
        );
        
        semesterComboBox.getItems().addAll(
            "1st Semester", "2nd Semester", "3rd Semester", "4th Semester",
            "5th Semester", "6th Semester", "7th Semester", "8th Semester", "9th Semester","10th Semester","11th Semester","12th Semester"
        );
        
        registerButton.setOnAction(e -> handleRegister());
        backButton.setOnAction(e -> handleBack());
    }
    
    @FXML
    private void handleRegister() {
        if (!validateInput()) {
            return;
        }
        
        Student student = new Student(
            usernameField.getText().trim(),
            passwordField.getText(),
            nameField.getText().trim(),
            emailField.getText().trim(),
            programComboBox.getValue(),
            semesterComboBox.getValue()
        );
        
        if (DataManager.registerStudent(student)) {
            showMessage("Registration successful! Please go back to login Page.", "success");
            clearFields();
        } else {
            showMessage("Username already exists. Please choose another.", "error");
        }
    }
    
    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Login.fxml"));
            Scene scene = new Scene(loader.load(), 800, 600);
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private boolean validateInput() {
        if (usernameField.getText().trim().isEmpty() ||
            passwordField.getText().isEmpty() ||
            confirmPasswordField.getText().isEmpty() ||
            nameField.getText().trim().isEmpty() ||
            emailField.getText().trim().isEmpty() ||
            programComboBox.getValue() == null ||
            semesterComboBox.getValue() == null) {
            
            showMessage("Please fill in all fields", "error");
            return false;
        }
        
        if (!passwordField.getText().equals(confirmPasswordField.getText())) {
            showMessage("Passwords do not match", "error");
            return false;
        }
        
        if (!emailField.getText().contains("@")) {
            showMessage("Please enter a valid email address", "error");
            return false;
        }
        
        return true;
    }
    
    private void clearFields() {
        usernameField.clear();
        passwordField.clear();
        confirmPasswordField.clear();
        nameField.clear();
        emailField.clear();
        programComboBox.setValue(null);
        semesterComboBox.setValue(null);
    }
    
    private void showMessage(String message, String type) {
        messageLabel.setText(message);
        messageLabel.getStyleClass().clear();
        messageLabel.getStyleClass().add("message-" + type);
    }
}
