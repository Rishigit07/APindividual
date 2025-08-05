package com.studentregistration.controller;

import com.studentregistration.model.Student;
import com.studentregistration.util.DataManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class ProfileController {
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private ComboBox<String> programComboBox;
    @FXML private ComboBox<String> semesterComboBox;
    @FXML private Button saveButton;
    @FXML private Button backButton;
    @FXML private Label messageLabel;
    
    @FXML
    private void initialize() {
        programComboBox.getItems().addAll(
            "Computer Science", "Information Technology", "Software Engineering",
            "Data Science", "Cybersecurity", "Computer Engineering","AI (Artificial intelligence)"
        );
        
        semesterComboBox.getItems().addAll(
            "1st Semester", "2nd Semester", "3rd Semester", "4th Semester",
            "5th Semester", "6th Semester", "7th Semester", "8th Semester","9th Semester","10th Semester","11th Semester","12th Semester"
        );
        
        loadStudentData();
        
        saveButton.setOnAction(e -> handleSave());
        backButton.setOnAction(e -> handleBack());
    }
    
    private void loadStudentData() {
        Student student = LoginController.getCurrentStudent();
        nameField.setText(student.getName());
        emailField.setText(student.getEmail());
        programComboBox.setValue(student.getProgram());
        semesterComboBox.setValue(student.getSemester());
    }
    
    @FXML
    private void handleSave() {
        if (!validateInput()) {
            return;
        }
        
        Student student = LoginController.getCurrentStudent();
        student.setName(nameField.getText().trim());
        student.setEmail(emailField.getText().trim());
        student.setProgram(programComboBox.getValue());
        student.setSemester(semesterComboBox.getValue());
        
        DataManager.updateStudent(student);
        LoginController.setCurrentStudent(student);
        
        showMessage("Profile updated successfully!", "success");
    }
    
    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Dashboard.fxml"));
            Scene scene = new Scene(loader.load(), 800, 600);
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private boolean validateInput() {
        if (nameField.getText().trim().isEmpty() ||
            emailField.getText().trim().isEmpty() ||
            programComboBox.getValue() == null ||
            semesterComboBox.getValue() == null) {
            
            showMessage("Please fill in all fields", "error");
            return false;
        }
        
        if (!emailField.getText().contains("@")) {
            showMessage("Please enter a valid email address", "error");
            return false;
        }
        
        return true;
    }
    
    private void showMessage(String message, String type) {
        messageLabel.setText(message);
        messageLabel.getStyleClass().clear();
        messageLabel.getStyleClass().add("message-" + type);
    }
}
