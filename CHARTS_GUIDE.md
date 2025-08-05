# Charts and Analytics Guide

The Student Course Registration System now includes comprehensive chart functionality to visualize academic data and statistics.

## Available Charts

### 1. Course Distribution (Pie Chart)
- **Purpose**: Shows the distribution of courses across different departments
- **Data Source**: All available courses grouped by department (CS, MATH, PHYS, etc.)
- **Features**: 
  - Interactive hover effects
  - Legend display
  - Percentage labels
  - Animated scaling on hover

### 2. Credits Analysis (Bar Chart)
- **Purpose**: Displays credit hours for each course
- **Data Source**: All courses with their respective credit values
- **Features**:
  - Color-coded bars
  - Hover effects with color changes
  - Clear axis labels
  - Responsive design

### 3. Enrollment Trends (Line Chart)
- **Purpose**: Shows student enrollment numbers for each course
- **Data Source**: Count of students registered for each course
- **Features**:
  - Smooth line connections
  - Data point markers
  - Trend visualization
  - Interactive tooltips

### 4. Academic Progress (Area Chart)
- **Purpose**: Displays cumulative credit hours over simulated semesters
- **Data Source**: Current student's registered courses grouped by semester
- **Features**:
  - Filled area visualization
  - Progress tracking
  - Semester-based timeline
  - Personal academic journey

## How to Access Charts

1. **Login** to your student account
2. Navigate to the **Dashboard**
3. Click the **"View Charts"** button
4. Browse through different chart tabs
5. Use the **"Refresh Data"** button to update charts with latest information

## Chart Features

### Interactive Elements
- **Hover Effects**: All chart elements respond to mouse hover
- **Animations**: Smooth transitions and scaling effects
- **Tooltips**: Contextual information on data points
- **Legends**: Clear identification of data series

### Data Visualization
- **Real-time Data**: Charts reflect current database information
- **Multiple Views**: Different chart types for various data perspectives
- **Statistics Display**: Summary statistics shown in header
- **Responsive Design**: Charts adapt to different screen sizes

## Sample Data Generation

The system automatically generates sample data for better chart visualization:
- **8 Sample Students** with varied course enrollments
- **Realistic Data Distribution** across different programs and semesters
- **Diverse Course Selections** to populate all chart types
- **Statistical Variety** for meaningful visualizations

## Chart Customization

### Styling
- **Professional Color Scheme**: Consistent with application theme
- **Modern Design**: Clean, readable chart layouts
- **Accessibility**: High contrast colors and clear fonts
- **Responsive Layout**: Adapts to different window sizes

### Data Refresh
- **Manual Refresh**: Click "Refresh Data" button
- **Automatic Updates**: Charts update when navigating back from other screens
- **Real-time Sync**: Reflects changes made in course registration

## Technical Implementation

### JavaFX Charts Used
- `PieChart` for distribution visualization
- `BarChart` for comparative analysis
- `LineChart` for trend analysis
- `AreaChart` for cumulative progress

### Data Processing
- **Statistical Calculations**: Automatic computation of averages, totals, and distributions
- **Data Grouping**: Intelligent categorization by department, semester, etc.
- **Trend Analysis**: Historical and predictive data visualization

## Testing Charts

To test chart functionality independently:

**Windows:**
\`\`\`cmd
test-charts.bat
\`\`\`

**Linux/Mac:**
\`\`\`bash
mvn exec:java -Dexec.mainClass="com.studentregistration.TestCharts"
\`\`\`

This will open a test application with sample charts to verify functionality.

## Troubleshooting Charts

### Common Issues

1. **Charts Not Displaying**
   - Ensure JavaFX is properly configured
   - Check console for error messages
   - Verify chart dependencies in pom.xml

2. **Empty Charts**
   - Register for courses to populate data
   - Use "Refresh Data" button
   - Check if sample data generation is working

3. **Styling Issues**
   - Verify CSS file is loading
   - Check chart-specific styles in styles.css
   - Ensure proper CSS class assignments

### Performance Optimization
- Charts are optimized for datasets up to 1000+ records
- Efficient data processing algorithms
- Minimal memory footprint
- Smooth animations without lag

## Future Enhancements

Potential chart additions:
- **Grade Distribution**: GPA and grade analysis
- **Time-based Trends**: Multi-semester progress tracking
- **Comparative Analysis**: Student vs. class averages
- **Predictive Analytics**: Course recommendation charts
- **Export Functionality**: Save charts as images or PDF

## Data Privacy

- **Personal Data**: Only your own academic data is displayed in personal charts
- **Aggregated Data**: Department and course statistics use anonymized data
- **Secure Processing**: All chart data processing happens locally
- **No External Sharing**: Chart data never leaves the application
