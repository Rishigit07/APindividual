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

public class ViewCoursesController {
    @FXML private TableView<Course> registeredCoursesTable;
    @FXML private TableColumn<Course, String> courseIdColumn;
    @FXML private TableColumn<Course, String> courseNameColumn;
    @FXML private TableColumn<Course, String> instructorColumn;
    @FXML private TableColumn<Course, Integer> creditsColumn;
    @FXML private TableColumn<Course, String> scheduleColumn;
    @FXML private Button deleteButton;
    @FXML private Button backButton;
    @FXML private Label messageLabel;
    @FXML private Label summaryLabel;
    
    @FXML
    private void initialize() {
        setupTable();
        loadRegisteredCourses();
        updateSummary();
        
        deleteButton.setOnAction(e -> handleDelete());
        backButton.setOnAction(e -> handleBack());
    }
    
    private void setupTable() {
        courseIdColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        courseNameColumn.setCellValueFactory(new PropertyValueFactory<>("courseName"));
        instructorColumn.setCellValueFactory(new PropertyValueFactory<>("instructor"));
        creditsColumn.setCellValueFactory(new PropertyValueFactory<>("credits"));
        scheduleColumn.setCellValueFactory(new PropertyValueFactory<>("schedule"));
    }
    
    private void loadRegisteredCourses() {
        Student currentStudent = LoginController.getCurrentStudent();
        registeredCoursesTable.getItems().setAll(currentStudent.getRegisteredCourses());
    }
    
    private void updateSummary() {
        Student currentStudent = LoginController.getCurrentStudent();
        int totalCourses = currentStudent.getRegisteredCourses().size();
        int totalCredits = currentStudent.getRegisteredCourses().stream()
                .mapToInt(Course::getCredits)
                .sum();
        
        summaryLabel.setText("Total Courses: " + totalCourses + " | Total Credits: " + totalCredits);
    }
    
    @FXML
    private void handleDelete() {
        Course selectedCourse = registeredCoursesTable.getSelectionModel().getSelectedItem();
        
        if (selectedCourse == null) {
            showMessage("Please select a course to delete", "error");
            return;
        }
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Course");
        alert.setHeaderText("Are you sure you want to delete this course?");
        alert.setContentText("Course: " + selectedCourse.getCourseName());
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                Student currentStudent = LoginController.getCurrentStudent();
                currentStudent.removeCourse(selectedCourse);
                
                DataManager.updateStudent(currentStudent);
                LoginController.setCurrentStudent(currentStudent);
                
                loadRegisteredCourses();
                updateSummary();
                showMessage("Course deleted successfully!", "success");
            }
        });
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
