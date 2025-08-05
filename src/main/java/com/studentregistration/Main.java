package com.studentregistration;

import com.studentregistration.util.ResourceChecker;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Main extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        try {
            // Check resources first
            ResourceChecker.checkResources();
            
            // Load FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Login.fxml"));
            if (loader.getLocation() == null) {
                System.err.println("Could not find Login.fxml");
                return;
            }
            
            Scene scene = new Scene(loader.load(), 800, 600);
            
            // Load CSS - handle if missing
            try {
                String cssPath = getClass().getResource("/css/styles.css").toExternalForm();
                scene.getStylesheets().add(cssPath);
                System.out.println("✓ CSS loaded successfully");
            } catch (Exception e) {
                System.err.println("✗ Could not load CSS: " + e.getMessage());
            }
            
            primaryStage.setTitle("Student Course Registration System");
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);
            
            // Set application icon - handle if missing
            try {
                primaryStage.getIcons().add(new Image(getClass().getResourceAsStream("/images/icon.png")));
            } catch (Exception e) {
                System.err.println("Could not load application icon: " + e.getMessage());
            }
            
            primaryStage.show();
            System.out.println("✓ Application started successfully");
            
        } catch (Exception e) {
            System.err.println("✗ Error starting application: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        System.out.println("Starting JavaFX Application...");
        launch(args);
    }
}
