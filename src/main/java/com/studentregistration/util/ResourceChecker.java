package com.studentregistration.util;

import java.io.InputStream;

/**
 * Utility class to check if resources are properly loaded
 */
public class ResourceChecker {
    
    public static void checkResources() {
        System.out.println("=== Resource Check ===");
        
        // Check background image
        InputStream imageStream = ResourceChecker.class.getResourceAsStream("/images/700x440px-infrastructure_college-building-1.jpg");
        if (imageStream != null) {
            System.out.println("✓ Background image found");
            try {
                imageStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("✗ Background image NOT found");
            System.out.println("  Expected location: src/main/resources/images/700x440px-infrastructure_college-building-1.jpg");
        }
        
        // Check CSS file
        InputStream cssStream = ResourceChecker.class.getResourceAsStream("/css/styles.css");
        if (cssStream != null) {
            System.out.println("✓ CSS file found");
            try {
                cssStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("✗ CSS file NOT found");
        }
        
        // Check FXML files
        String[] fxmlFiles = {"Login.fxml", "Register.fxml", "Dashboard.fxml", "Profile.fxml", "RegisterCourse.fxml", "ViewCourses.fxml", "Charts.fxml"};
        for (String fxmlFile : fxmlFiles) {
            InputStream fxmlStream = ResourceChecker.class.getResourceAsStream("/fxml/" + fxmlFile);
            if (fxmlStream != null) {
                System.out.println("✓ " + fxmlFile + " found");
                try {
                    fxmlStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("✗ " + fxmlFile + " NOT found");
            }
        }
        
        System.out.println("=== End Resource Check ===");
    }
    
    public static void main(String[] args) {
        checkResources();
    }
}
