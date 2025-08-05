# JavaFX Setup Guide

This guide will help you resolve the "JavaFX runtime components are missing" error and run the Student Course Registration System successfully.

## Solution Methods

### Method 1: Using Maven JavaFX Plugin (Recommended)

1. **Install Prerequisites:**
   - Java 11 or higher
   - Maven 3.6 or higher

2. **Run the application:**
   \`\`\`bash
   # Clean and compile
   mvn clean compile
   
   # Run with JavaFX plugin
   mvn javafx:run
   \`\`\`

3. **For Windows users:**
   - Double-click `run.bat`
   
4. **For Linux/Mac users:**
   - Make the script executable: `chmod +x run.sh`
   - Run: `./run.sh`

### Method 2: Manual JavaFX Installation

1. **Download JavaFX SDK:**
   - Go to https://openjfx.io/
   - Download JavaFX SDK for your platform
   - Extract to a folder (e.g., `C:\javafx-sdk-19` or `/opt/javafx-sdk-19`)

2. **Set Environment Variables:**
   
   **Windows:**
   \`\`\`cmd
   set PATH_TO_FX=C:\javafx-sdk-19\lib
   \`\`\`
   
   **Linux/Mac:**
   \`\`\`bash
   export PATH_TO_FX=/path/to/javafx-sdk-19/lib
   \`\`\`

3. **Compile and Run:**
   \`\`\`bash
   # Compile
   javac --module-path %PATH_TO_FX% --add-modules javafx.controls,javafx.fxml -d out src/main/java/com/studentregistration/*.java src/main/java/com/studentregistration/*/*.java
   
   # Run
   java --module-path %PATH_TO_FX% --add-modules javafx.controls,javafx.fxml -cp out com.studentregistration.Main
   \`\`\`

### Method 3: Using IDE (IntelliJ IDEA)

1. **Open Project in IntelliJ IDEA**

2. **Configure JavaFX:**
   - Go to File → Project Structure → Libraries
   - Click "+" → Java
   - Navigate to JavaFX SDK lib folder
   - Select all JAR files

3. **Configure Run Configuration:**
   - Run → Edit Configurations
   - Add VM options: `--module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml`

4. **Run the Main class**

### Method 4: Using Eclipse

1. **Open Project in Eclipse**

2. **Add JavaFX to Build Path:**
   - Right-click project → Properties
   - Java Build Path → Libraries → Add External JARs
   - Add all JavaFX JAR files

3. **Configure Run Configuration:**
   - Run → Run Configurations
   - Arguments tab → VM arguments:
   \`\`\`
   --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml
   \`\`\`

## Troubleshooting

### Common Issues:

1. **"Module not found" error:**
   - Ensure all JavaFX modules are in the module path
   - Check that module-info.java is correctly configured

2. **"FXML Load Exception":**
   - Verify FXML files are in the correct resources folder
   - Check controller class names in FXML files

3. **"CSS not loading":**
   - Ensure CSS files are in resources/css folder
   - Check file paths in the code

4. **"Images not displaying":**
   - Place background image in resources/images folder
   - Verify image file name matches the CSS reference

### Platform-Specific Notes:

**Windows:**
- Use backslashes in paths: `C:\javafx-sdk-19\lib`
- May need to run as administrator

**macOS:**
- Use forward slashes in paths: `/Users/username/javafx-sdk-19/lib`
- May need to allow app in Security & Privacy settings

**Linux:**
- Use forward slashes in paths: `/opt/javafx-sdk-19/lib`
- Ensure execute permissions on scripts

## Verification Steps

1. **Check Java Version:**
   \`\`\`bash
   java --version
   \`\`\`

2. **Check Maven Version:**
   \`\`\`bash
   mvn --version
   \`\`\`

3. **Test JavaFX Installation:**
   \`\`\`bash
   java --module-path /path/to/javafx/lib --add-modules javafx.controls --list-modules | grep javafx
   \`\`\`

## Alternative: Using OpenJDK with JavaFX

1. **Download OpenJDK with JavaFX:**
   - Liberica JDK Full (includes JavaFX): https://bell-sw.com/pages/downloads/
   - Azul Zulu FX (includes JavaFX): https://www.azul.com/downloads/

2. **Install and set as default JDK**

3. **Run normally:**
   \`\`\`bash
   mvn clean compile exec:java -Dexec.mainClass="com.studentregistration.Main"
   \`\`\`

## Success Indicators

When everything is working correctly, you should see:
- Application window opens with the login screen
- Background image displays properly
- CSS styling is applied
- No console errors related to JavaFX modules

If you continue to have issues, please check:
1. Java version compatibility
2. JavaFX version compatibility
3. Module path configuration
4. File permissions and locations
