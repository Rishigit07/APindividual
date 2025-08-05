# Background Image Setup Guide

This guide will help you properly set up the college building background image in your JavaFX application.

## Image Details
- **Filename**: `700x440px-infrastructure_college-building-1.jpg`
- **Location**: `src/main/resources/images/`
- **Description**: Modern IIMS College building with contemporary architecture
- **Usage**: Background for login and registration screens

## Setup Steps

### 1. Verify Image Location
The image should be located at:
\`\`\`
src/main/resources/images/700x440px-infrastructure_college-building-1.jpg
\`\`\`

### 2. Check Resource Loading
Run the resource checker to verify all files are in place:

**Windows:**
\`\`\`cmd
check-resources.bat
\`\`\`

**Manual check:**
\`\`\`bash
mvn exec:java -Dexec.mainClass="com.studentregistration.util.ResourceChecker"
\`\`\`

### 3. CSS Configuration
The CSS now includes:
- Proper image path reference
- Background overlay for text readability
- Fallback gradient if image fails to load
- Enhanced form styling for better visibility

## Troubleshooting

### Image Not Showing
1. **Check file location**: Ensure the image is in the correct folder
2. **Verify file name**: Must match exactly (case-sensitive)
3. **Check console output**: Look for resource loading messages
4. **CSS path**: Verify the CSS path `../images/` is correct

### Common Issues

#### Issue 1: File Not Found
**Symptoms**: Console shows "Background image NOT found"
**Solution**: 
- Ensure image is in `src/main/resources/images/` folder
- Check filename matches exactly
- Rebuild project: `mvn clean compile`

#### Issue 2: CSS Not Loading
**Symptoms**: No styling applied, plain JavaFX appearance
**Solution**:
- Verify CSS file exists in `src/main/resources/css/styles.css`
- Check console for CSS loading messages
- Ensure CSS path is correct in FXML files

#### Issue 3: Image Path Issues
**Symptoms**: CSS loads but background doesn't show
**Solution**:
- CSS uses relative path `../images/` from css folder
- Ensure folder structure is correct
- Try absolute path if needed: `/images/filename.jpg`

### Alternative Image Formats
If you have the image in a different format:
1. Convert to JPG format
2. Rename to match the expected filename
3. Place in the resources/images folder

### Testing Background
The updated CSS includes:
- **Overlay**: Semi-transparent dark overlay for better text readability
- **Fallback**: Gradient background if image fails to load
- **Enhanced forms**: Better visibility with improved shadows and borders

## Project Structure
\`\`\`
src/
├── main/
│   ├── java/
│   │   └── com/studentregistration/
│   │       ├── Main.java
│   │       └── util/
│   │           └── ResourceChecker.java
│   └── resources/
│       ├── css/
│       │   └── styles.css
│       ├── fxml/
│       │   └── *.fxml files
│       └── images/
│           └── 700x440px-infrastructure_college-building-1.jpg  ← Your image here
\`\`\`

## Verification Steps

1. **Run Resource Check**:
   \`\`\`bash
   mvn exec:java -Dexec.mainClass="com.studentregistration.util.ResourceChecker"
   \`\`\`

2. **Expected Output**:
   \`\`\`
   === Resource Check ===
   ✓ Background image found
   ✓ CSS file found
   ✓ Login.fxml found
   ...
   === End Resource Check ===
   \`\`\`

3. **Run Application**:
   \`\`\`bash
   mvn javafx:run
   \`\`\`

4. **Visual Verification**:
   - Login screen should show college building background
   - Form should have semi-transparent white background
   - Text should be clearly readable over the image

## Image Optimization
The current CSS configuration:
- **Background Size**: `cover` - scales image to cover entire container
- **Background Position**: `center` - centers the image
- **Background Repeat**: `no-repeat` - prevents image tiling
- **Overlay**: Dark semi-transparent layer for text readability

## Success Indicators
When working correctly, you should see:
- ✓ College building image as background on login/register screens
- ✓ Semi-transparent form containers over the image
- ✓ Clear, readable text with proper contrast
- ✓ Professional appearance matching the college theme

If you continue to have issues, run the resource checker and check the console output for specific error messages.
