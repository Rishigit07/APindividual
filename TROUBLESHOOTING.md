# GUI Not Showing - Troubleshooting Guide

If the application is running but not showing the GUI, follow these steps:

## Step 1: Test Basic JavaFX Functionality

Run the test GUI first to verify JavaFX is working:

**Windows:**
\`\`\`cmd
test-gui.bat
\`\`\`

**Linux/Mac:**
\`\`\`bash
chmod +x test-gui.sh
./test-gui.sh
\`\`\`

**Or manually:**
\`\`\`bash
mvn exec:java -Dexec.mainClass="com.studentregistration.TestGUI"
\`\`\`

## Step 2: Check Console Output

Look for these messages in the console:
- "Starting JavaFX Application..."
- "CSS loaded successfully"
- "Application started successfully"

If you see error messages, they will help identify the issue.

## Step 3: Common Issues and Solutions

### Issue 1: FXML Files Not Found
**Symptoms:** "Could not find Login.fxml" in console
**Solution:** 
- Ensure FXML files are in `src/main/resources/fxml/` folder
- Check file names match exactly (case-sensitive)

### Issue 2: CSS Not Loading
**Symptoms:** GUI appears but without styling
**Solution:**
- Ensure CSS file is in `src/main/resources/css/` folder
- Check the CSS file path in Main.java

### Issue 3: Background Image Missing
**Symptoms:** Login screen has solid color background instead of image
**Solution:**
- Add your background image to `src/main/resources/images/` folder
- Name it exactly: `700x440px-infrastructure_college-building-1.jpg`
- Uncomment the background-image line in styles.css

### Issue 4: Module Path Issues
**Symptoms:** Application starts but window doesn't appear
**Solution:**
\`\`\`bash
# Try running with explicit module path
java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml -cp target/classes com.studentregistration.Main
\`\`\`

### Issue 5: Display/Graphics Issues
**Symptoms:** Application runs but no window visible
**Solution:**
- Try running with software rendering:
\`\`\`bash
java -Dprism.order=sw -jar your-app.jar
\`\`\`
- Or force specific graphics pipeline:
\`\`\`bash
java -Dprism.order=d3d -jar your-app.jar
\`\`\`

## Step 4: Platform-Specific Issues

### Windows:
- Run Command Prompt as Administrator
- Check Windows Defender isn't blocking the application
- Try different graphics drivers

### macOS:
- Allow the application in Security & Privacy settings
- Try running from Terminal instead of Finder

### Linux:
- Install required graphics libraries:
\`\`\`bash
sudo apt-get install openjfx
\`\`\`
- Check X11 forwarding if using SSH

## Step 5: Alternative Running Methods

### Method 1: Direct Java Execution
\`\`\`bash
# Compile first
javac -cp "lib/*" src/main/java/com/studentregistration/*.java src/main/java/com/studentregistration/*/*.java -d target/classes

# Run
java -cp "target/classes:lib/*" com.studentregistration.Main
\`\`\`

### Method 2: Using Maven Exec Plugin
\`\`\`bash
mvn clean compile exec:java -Dexec.mainClass="com.studentregistration.Main"
\`\`\`

### Method 3: Create Fat JAR
\`\`\`bash
mvn clean package
java -jar target/student-course-registration-1.0.0.jar
\`\`\`

## Step 6: Debug Mode

Add these JVM arguments for debugging:
\`\`\`bash
-Djavafx.verbose=true -Dprism.verbose=true -Dprism.debug=true
\`\`\`

## Step 7: Minimal Working Example

If nothing works, try this minimal JavaFX application:

\`\`\`java
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MinimalTest extends Application {
    public void start(Stage stage) {
        Label label = new Label("JavaFX is working!");
        Scene scene = new Scene(new StackPane(label), 300, 200);
        stage.setScene(scene);
        stage.setTitle("Test");
        stage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
\`\`\`

## Getting Help

If none of these solutions work, please provide:
1. Your operating system and version
2. Java version (`java --version`)
3. Complete console output
4. Any error messages
5. Results from running the test GUI

This information will help diagnose the specific issue with your setup.
