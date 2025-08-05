# Student Course Registration System

A comprehensive JavaFX desktop application that demonstrates modern GUI development with event handling, data binding, scene switching, and file interaction capabilities.

## Features

### 🔐 Authentication System
- **Login**: Secure user authentication with file-based validation
- **Registration**: New student registration with comprehensive form validation
- **Session Management**: Maintains user session throughout the application

### 📊 Dashboard
- **Welcome Interface**: Personalized greeting with student statistics
- **Navigation Hub**: Easy access to all application features
- **Real-time Stats**: Display of registered courses and total credits

### 👤 Student Profile Management
- **View Profile**: Display student information (Name, Email, Program, Semester)
- **Edit Profile**: Modify personal details with form validation
- **Data Persistence**: Automatic saving of profile changes

### 📚 Course Management
- **Course Registration**: Browse and register for available courses
- **Multi-selection**: Register for multiple courses simultaneously
- **Course Catalog**: Comprehensive list with course details (ID, Name, Instructor, Credits, Schedule)

### 📋 Course Tracking
- **View Registered Courses**: TableView display of enrolled courses
- **Course Removal**: Delete courses with confirmation dialog
- **Summary Statistics**: Track total courses and credits

### 💾 Data Management
- **File I/O**: Persistent data storage using serialization
- **Default Data**: Pre-loaded course catalog
- **Data Integrity**: Automatic data validation and backup

## Technical Implementation

### Architecture
- **MVC Pattern**: Clean separation of Model, View, and Controller
- **FXML Integration**: Scene Builder compatible FXML files
- **CSS Styling**: Professional UI with custom stylesheets
- **Event Handling**: Comprehensive event management system

### JavaFX Components Used
- **Scene & Stage Management**: Multi-scene navigation
- **Layout Containers**: VBox, HBox, GridPane, BorderPane
- **Controls**: TableView, ComboBox, TextField, Button, Label
- **Dialogs**: Alert dialogs for confirmations and messages
- **Styling**: CSS integration with custom themes

### Data Models
- **Student Class**: Complete student information management
- **Course Class**: Course details with proper encapsulation
- **Serialization**: Object persistence for data storage

## Project Structure

\`\`\`
src/
├── main/
│   ├── java/
│   │   └── com/studentregistration/
│   │       ├── Main.java                    # Application entry point
│   │       ├── controller/                  # FXML Controllers
│   │       │   ├── LoginController.java
│   │       │   ├── RegisterController.java
│   │       │   ├── DashboardController.java
│   │       │   ├── ProfileController.java
│   │       │   ├── RegisterCourseController.java
│   │       │   └── ViewCoursesController.java
│   │       ├── model/                       # Data Models
│   │       │   ├── Student.java
│   │       │   └── Course.java
│   │       └── util/                        # Utility Classes
│   │           └── DataManager.java
│   └── resources/
│       ├── fxml/                           # FXML Files
│       │   ├── Login.fxml
│       │   ├── Register.fxml
│       │   ├── Dashboard.fxml
│       │   ├── Profile.fxml
│       │   ├── RegisterCourse.fxml
│       │   └── ViewCourses.fxml
│       ├── css/                            # Stylesheets
│       │   └── styles.css
│       └── images/                         # Images
│           ├── 700x440px-infrastructure_college-building-1.jpg
│           └── icon.png
\`\`\`

## Requirements Met

### Functional Requirements ✅
- [x] Login Page with file-based validation
- [x] Dashboard with navigation and welcome message
- [x] Student Profile with editable form
- [x] Course Registration with selection interface
- [x] View Registered Courses with TableView
- [x] Exit with confirmation dialog

### Technical Requirements ✅
- [x] JavaFX GUI development
- [x] FXML integration
- [x] Scene, Stage, and layout management
- [x] Event handling implementation
- [x] File I/O for data persistence
- [x] CSS styling with background images
- [x] Login and Register functionality

## How to Run

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher
- JavaFX 17 (included in dependencies)

### Running the Application

1. **Clone the repository**
   \`\`\`bash
   git clone <repository-url>
   cd student-course-registration
   \`\`\`

2. **Compile and run with Maven**
   \`\`\`bash
   mvn clean compile
   mvn javafx:run
   \`\`\`

3. **Alternative: Create executable JAR**
   \`\`\`bash
   mvn clean package
   java -jar target/student-course-registration-1.0.0.jar
   \`\`\`

### Default Test Accounts
The application starts with no pre-registered users. Use the "Register" button to create a new account, then login with your credentials.

## Usage Guide

1. **First Time Setup**
   - Click "Register" to create a new student account
   - Fill in all required information
   - Click "Register" to save your account

2. **Login**
   - Enter your username and password
   - Click "Login" to access the dashboard

3. **Profile Management**
   - Click "Student Profile" from dashboard
   - Edit your information as needed
   - Click "Save Changes" to update

4. **Course Registration**
   - Click "Register Course" from dashboard
   - Select courses using Ctrl+Click for multiple selection
   - Click "Register Selected Courses"

5. **View Courses**
   - Click "View Courses" from dashboard
   - Select a course and click "Delete" to remove
   - View summary statistics at the top

## Features Demonstrated

### Event Handling
- Button click events
- Table selection events
- Form validation events
- Window close events

### Data Binding
- TableView data binding
- ComboBox data binding
- Form field binding
- Real-time statistics updates

### Scene Switching
- Login to Dashboard navigation
- Dashboard to feature navigation
- Back navigation implementation
- Session state management

### File Interaction
- Student data persistence
- Course catalog management
- Serialization/Deserialization
- Default data initialization

## Customization

### Adding New Courses
Modify the `getDefaultCourses()` method in `DataManager.java` to add new courses to the catalog.

### Styling Changes
Edit `src/main/resources/css/styles.css` to customize the application appearance.

### Background Image
Replace `700x440px-infrastructure_college-building-1.jpg` in the images folder with your preferred background.

## License

This project is created for educational purposes and demonstrates JavaFX application development best practices.
