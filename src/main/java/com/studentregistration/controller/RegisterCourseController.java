package com.studentregistration.controller;

import com.studentregistration.model.Course;
import com.studentregistration.model.Student;
import com.studentregistration.util.DataManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.util.List;
import java.util.stream.Collectors;

public class RegisterCourseController {
    @FXML private TableView<Course> availableCoursesTable;
    @FXML private TableColumn<Course, String> courseIdColumn;
    @FXML private TableColumn<Course, String> courseNameColumn;
    @FXML private TableColumn<Course, String> instructorColumn;
    @FXML private TableColumn<Course, Integer> creditsColumn;
    @FXML private TableColumn<Course, String> scheduleColumn;
    @FXML private Button registerButton;
    @FXML private Button backButton;
    @FXML private Label messageLabel;
    
    @FXML
    private void initialize() {
        setupTable();
        loadAvailableCourses();
        
        registerButton.setOnAction(e -> handleRegister());
        backButton.setOnAction(e -> handleBack());
    }
    
    private void setupTable() {
        courseIdColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        courseNameColumn.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        instructorColumn.setCellValueFactory(new PropertyValueFactory<>("instructor"));
        creditsColumn.setCellValueFactory(new PropertyValueFactory<>("credits"));
        scheduleColumn.setCellValueFactory(new PropertyValueFactory<>("schedule"));
        
        availableCoursesTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }
    
    private void loadAvailableCourses() {
        List<Course> allCourses = DataManager.loadCourses();
        Student currentStudent = LoginController.getCurrentStudent();
        
        // Filter out already registered courses
        List<Course> availableCourses = allCourses.stream()
                .filter(course -> !currentStudent.getRegisteredCourses().contains(course))
                .collect(Collectors.toList());
        
        availableCoursesTable.getItems().setAll(availableCourses);
    }
    
    @FXML
    private void handleRegister() {
        List<Course> selectedCourses = availableCoursesTable.getSelectionModel().getSelectedItems();
        
        if (selectedCourses.isEmpty()) {
            showMessage("Please select at least one course to register", "error");
            return;
        }
        
        Student currentStudent = LoginController.getCurrentStudent();
        for (Course course : selectedCourses) {
            currentStudent.addCourse(course);
        }
        
        DataManager.updateStudent(currentStudent);
        LoginController.setCurrentStudent(currentStudent);
        
        showMessage("Successfully registered for " + selectedCourses.size() + " course(s)!", "success");
        loadAvailableCourses(); // Refresh the table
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
    
    private void showMessage(String message, String type) {
        messageLabel.setText(message);
        messageLabel.getStyleClass().clear();
        messageLabel.getStyleClass().add("message-" + type);
    }
}
