package com.studentregistration.controller;

import com.studentregistration.model.Course;
import com.studentregistration.model.Student;
import com.studentregistration.util.DataManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ChartsController {
    @FXML private TabPane chartsTabPane;
    @FXML private Tab courseDistributionTab;
    @FXML private Tab creditsAnalysisTab;
    @FXML private Tab enrollmentTrendsTab;
    @FXML private Tab studentProgressTab;
    @FXML private Button backButton;
    @FXML private Label statsLabel;
    
    // Chart containers
    @FXML private PieChart courseDistributionChart;
    @FXML private BarChart<String, Number> creditsBarChart;
    @FXML private LineChart<String, Number> enrollmentLineChart;
    @FXML private AreaChart<String, Number> progressAreaChart;
    
    @FXML
    private void initialize() {
        setupCharts();
        loadChartData();
        updateStatsLabel();
        
        backButton.setOnAction(e -> handleBack());
    }
    
    private void setupCharts() {
        // Setup Course Distribution Pie Chart
        courseDistributionChart.setTitle("Course Distribution by Department");
        courseDistributionChart.setLegendVisible(true);
        courseDistributionChart.setLabelsVisible(true);
        
        // Setup Credits Bar Chart
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Courses");
        yAxis.setLabel("Credits");
        creditsBarChart.setTitle("Credits per Course");
        creditsBarChart.setLegendVisible(false);
        
        // Setup Enrollment Line Chart
        CategoryAxis enrollmentXAxis = new CategoryAxis();
        NumberAxis enrollmentYAxis = new NumberAxis();
        enrollmentXAxis.setLabel("Courses");
        enrollmentYAxis.setLabel("Number of Students");
        enrollmentLineChart.setTitle("Course Enrollment Trends");
        enrollmentLineChart.setCreateSymbols(true);
        
        // Setup Progress Area Chart
        CategoryAxis progressXAxis = new CategoryAxis();
        NumberAxis progressYAxis = new NumberAxis();
        progressXAxis.setLabel("Semester Progress");
        progressYAxis.setLabel("Cumulative Credits");
        progressAreaChart.setTitle("Student Academic Progress");
        progressAreaChart.setCreateSymbols(true);
    }
    
    private void loadChartData() {
        loadCourseDistributionData();
        loadCreditsAnalysisData();
        loadEnrollmentTrendsData();
        loadStudentProgressData();
    }
    
    private void loadCourseDistributionData() {
        List<Course> allCourses = DataManager.loadCourses();
        Map<String, Integer> departmentCount = new HashMap<>();
        
        for (Course course : allCourses) {
            String department = extractDepartment(course.getCourseId());
            departmentCount.put(department, departmentCount.getOrDefault(department, 0) + 1);
        }
        
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();
        for (Map.Entry<String, Integer> entry : departmentCount.entrySet()) {
            pieChartData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
        }
        
        courseDistributionChart.setData(pieChartData);
        
        // Add hover effects
        for (PieChart.Data data : pieChartData) {
            data.getNode().setOnMouseEntered(e -> {
                data.getNode().setStyle("-fx-scale-x: 1.1; -fx-scale-y: 1.1;");
            });
            data.getNode().setOnMouseExited(e -> {
                data.getNode().setStyle("-fx-scale-x: 1.0; -fx-scale-y: 1.0;");
            });
        }
    }
    
    private void loadCreditsAnalysisData() {
        List<Course> allCourses = DataManager.loadCourses();
        
        XYChart.Series<String, Number> creditsSeries = new XYChart.Series<>();
        creditsSeries.setName("Credits");
        
        for (Course course : allCourses) {
            creditsSeries.getData().add(new XYChart.Data<>(
                course.getCourseId(), 
                course.getCredits()
            ));
        }
        
        creditsBarChart.getData().clear();
        creditsBarChart.getData().add(creditsSeries);
        
        // Add animation and styling
        for (XYChart.Data<String, Number> data : creditsSeries.getData()) {
            data.getNode().setOnMouseEntered(e -> {
                data.getNode().setStyle("-fx-bar-fill: #3498db;");
            });
            data.getNode().setOnMouseExited(e -> {
                data.getNode().setStyle("-fx-bar-fill: #2980b9;");
            });
        }
    }
    
    private void loadEnrollmentTrendsData() {
        List<Course> allCourses = DataManager.loadCourses();
        List<Student> allStudents = DataManager.loadStudents();
        
        Map<String, Integer> courseEnrollment = new HashMap<>();
        
        // Count enrollments for each course
        for (Student student : allStudents) {
            for (Course course : student.getRegisteredCourses()) {
                courseEnrollment.put(course.getCourseId(), 
                    courseEnrollment.getOrDefault(course.getCourseId(), 0) + 1);
            }
        }
        
        XYChart.Series<String, Number> enrollmentSeries = new XYChart.Series<>();
        enrollmentSeries.setName("Enrolled Students");
        
        for (Course course : allCourses) {
            int enrollment = courseEnrollment.getOrDefault(course.getCourseId(), 0);
            enrollmentSeries.getData().add(new XYChart.Data<>(
                course.getCourseId(), 
                enrollment
            ));
        }
        
        enrollmentLineChart.getData().clear();
        enrollmentLineChart.getData().add(enrollmentSeries);
    }
    
    private void loadStudentProgressData() {
        Student currentStudent = LoginController.getCurrentStudent();
        
        XYChart.Series<String, Number> progressSeries = new XYChart.Series<>();
        progressSeries.setName("Cumulative Credits");
        
        // Simulate semester progress
        List<Course> registeredCourses = currentStudent.getRegisteredCourses();
        int cumulativeCredits = 0;
        
        // Group courses by simulated semesters
        int coursesPerSemester = Math.max(1, registeredCourses.size() / 4); // Assume 4 semesters
        
        for (int semester = 1; semester <= 4; semester++) {
            int startIndex = (semester - 1) * coursesPerSemester;
            int endIndex = Math.min(semester * coursesPerSemester, registeredCourses.size());
            
            for (int i = startIndex; i < endIndex; i++) {
                if (i < registeredCourses.size()) {
                    cumulativeCredits += registeredCourses.get(i).getCredits();
                }
            }
            
            progressSeries.getData().add(new XYChart.Data<>(
                "Semester " + semester, 
                cumulativeCredits
            ));
        }
        
        progressAreaChart.getData().clear();
        progressAreaChart.getData().add(progressSeries);
    }
    
    private String extractDepartment(String courseId) {
        // Extract department from course ID (e.g., "CS101" -> "CS")
        return courseId.replaceAll("\\d+", "");
    }
    
    private void updateStatsLabel() {
        List<Student> allStudents = DataManager.loadStudents();
        List<Course> allCourses = DataManager.loadCourses();
        
        int totalStudents = allStudents.size();
        int totalCourses = allCourses.size();
        int totalEnrollments = allStudents.stream()
            .mapToInt(s -> s.getRegisteredCourses().size())
            .sum();
        
        double avgEnrollment = totalStudents > 0 ? (double) totalEnrollments / totalStudents : 0;
        
        statsLabel.setText(String.format(
            "Total Students: %d | Total Courses: %d | Total Enrollments: %d | Avg per Student: %.1f",
            totalStudents, totalCourses, totalEnrollments, avgEnrollment
        ));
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
    
    @FXML
    private void refreshCharts() {
        loadChartData();
        updateStatsLabel();
    }
}
