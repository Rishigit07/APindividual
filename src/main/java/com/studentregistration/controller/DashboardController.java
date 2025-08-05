package com.studentregistration.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.util.Optional;

public class DashboardController {
    @FXML private Label welcomeLabel;
    @FXML private Button profileButton;
    @FXML private Button registerCourseButton;
    @FXML private Button viewCoursesButton;
    @FXML private Button logoutButton;
    @FXML private Button exitButton;
    @FXML private Label statsLabel;
    @FXML private Button chartsButton; // Added charts button
    
    @FXML
    private void initialize() {
        // Generate sample data for better chart visualization
        com.studentregistration.util.ChartDataGenerator.generateSampleData();
        
        welcomeLabel.setText("Welcome, " + LoginController.getCurrentStudent().getName() + "!");
        updateStats();
        
        profileButton.setOnAction(e -> openProfile());
        registerCourseButton.setOnAction(e -> openRegisterCourse());
        viewCoursesButton.setOnAction(e -> openViewCourses());
        chartsButton.setOnAction(e -> openCharts());
        logoutButton.setOnAction(e -> handleLogout());
        exitButton.setOnAction(e -> handleExit());
    }
    
    private void updateStats() {
        int registeredCourses = LoginController.getCurrentStudent().getRegisteredCourses().size();
        int totalCredits = LoginController.getCurrentStudent().getRegisteredCourses().stream()
                .mapToInt(course -> course.getCredits())
                .sum();
        
        statsLabel.setText("Registered Courses: " + registeredCourses + " | Total Credits: " + totalCredits);
    }
    
    @FXML
    private void openProfile() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Profile.fxml"));
            Scene scene = new Scene(loader.load(), 800, 600);
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            
            Stage stage = (Stage) profileButton.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void openRegisterCourse() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/RegisterCourse.fxml"));
            Scene scene = new Scene(loader.load(), 800, 600);
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            
            Stage stage = (Stage) registerCourseButton.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void openViewCourses() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/ViewCourses.fxml"));
            Scene scene = new Scene(loader.load(), 800, 600);
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            
            Stage stage = (Stage) viewCoursesButton.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Login.fxml"));
            Scene scene = new Scene(loader.load(), 800, 600);
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleExit() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Exit Application");
        alert.setHeaderText("Are you sure you want to exit?");
        alert.setContentText("Any unsaved changes will be lost.");
        
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            System.exit(0);
        }
    }
    
    @FXML
    private void openCharts() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Charts.fxml"));
            Scene scene = new Scene(loader.load(), 900, 700);
            scene.getStylesheets().add(getClass().getResource("/css/styles.css").toExternalForm());
            
            Stage stage = (Stage) chartsButton.getScene().getWindow();
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
