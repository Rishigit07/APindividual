package com.studentregistration.util;

import com.studentregistration.model.Course;
import com.studentregistration.model.Student;

import java.util.*;

/**
 * Utility class for generating sample data for charts and analytics
 */
public class ChartDataGenerator {
    
    /**
     * Generate sample students with varied course enrollments for better chart visualization
     */
    public static void generateSampleData() {
        List<Student> students = DataManager.loadStudents();
        List<Course> courses = DataManager.loadCourses();
        
        // If we already have students, don't generate more
        if (students.size() > 5) {
            return;
        }
        
        // Create sample students
        String[] sampleNames = {
            "Alice Johnson", "Bob Smith", "Carol Davis", "David Wilson", 
            "Emma Brown", "Frank Miller", "Grace Lee", "Henry Taylor"
        };
        
        String[] programs = {
            "Computer Science", "Information Technology", "Software Engineering", "Data Science"
        };
        
        String[] semesters = {
            "1st Semester", "2nd Semester", "3rd Semester", "4th Semester",
            "5th Semester", "6th Semester", "7th Semester", "8th Semester"
        };
        
        Random random = new Random();
        
        for (int i = 0; i < sampleNames.length; i++) {
            String username = "student" + (i + 1);
            String password = "password123";
            String name = sampleNames[i];
            String email = username + "@university.edu";
            String program = programs[random.nextInt(programs.length)];
            String semester = semesters[random.nextInt(semesters.length)];
            
            Student student = new Student(username, password, name, email, program, semester);
            
            // Randomly assign courses to students
            int numCourses = random.nextInt(4) + 2; // 2-5 courses per student
            List<Course> shuffledCourses = new ArrayList<>(courses);
            Collections.shuffle(shuffledCourses);
            
            for (int j = 0; j < Math.min(numCourses, shuffledCourses.size()); j++) {
                student.addCourse(shuffledCourses.get(j));
            }
            
            students.add(student);
        }
        
        DataManager.saveStudents(students);
        System.out.println("Generated " + sampleNames.length + " sample students for better chart visualization");
    }
    
    /**
     * Calculate various statistics for dashboard display
     */
    public static Map<String, Object> calculateStatistics() {
        List<Student> students = DataManager.loadStudents();
        List<Course> courses = DataManager.loadCourses();
        
        Map<String, Object> stats = new HashMap<>();
        
        // Basic counts
        stats.put("totalStudents", students.size());
        stats.put("totalCourses", courses.size());
        
        // Enrollment statistics
        int totalEnrollments = students.stream()
            .mapToInt(s -> s.getRegisteredCourses().size())
            .sum();
        stats.put("totalEnrollments", totalEnrollments);
        
        double avgEnrollmentPerStudent = students.size() > 0 ? 
            (double) totalEnrollments / students.size() : 0;
        stats.put("avgEnrollmentPerStudent", avgEnrollmentPerStudent);
        
        // Course popularity
        Map<String, Integer> coursePopularity = new HashMap<>();
        for (Student student : students) {
            for (Course course : student.getRegisteredCourses()) {
                coursePopularity.put(course.getCourseId(), 
                    coursePopularity.getOrDefault(course.getCourseId(), 0) + 1);
            }
        }
        stats.put("coursePopularity", coursePopularity);
        
        // Department distribution
        Map<String, Integer> departmentDistribution = new HashMap<>();
        for (Course course : courses) {
            String department = course.getCourseId().replaceAll("\\d+", "");
            departmentDistribution.put(department, 
                departmentDistribution.getOrDefault(department, 0) + 1);
        }
        stats.put("departmentDistribution", departmentDistribution);
        
        // Credit distribution
        Map<Integer, Integer> creditDistribution = new HashMap<>();
        for (Course course : courses) {
            creditDistribution.put(course.getCredits(), 
                creditDistribution.getOrDefault(course.getCredits(), 0) + 1);
        }
        stats.put("creditDistribution", creditDistribution);
        
        return stats;
    }
    
    /**
     * Get the most popular courses
     */
    public static List<Map.Entry<String, Integer>> getMostPopularCourses(int limit) {
        Map<String, Object> stats = calculateStatistics();
        @SuppressWarnings("unchecked")
        Map<String, Integer> coursePopularity = (Map<String, Integer>) stats.get("coursePopularity");
        
        return coursePopularity.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .limit(limit)
            .collect(ArrayList::new, (list, entry) -> list.add(entry), ArrayList::addAll);
    }
    
    /**
     * Get enrollment trends data for line chart
     */
    public static Map<String, Integer> getEnrollmentTrends() {
        List<Student> students = DataManager.loadStudents();
        Map<String, Integer> trends = new LinkedHashMap<>();
        
        // Group students by semester and count enrollments
        Map<String, List<Student>> studentsBySemester = new HashMap<>();
        for (Student student : students) {
            studentsBySemester.computeIfAbsent(student.getSemester(), k -> new ArrayList<>()).add(student);
        }
        
        // Calculate average enrollments per semester
        for (Map.Entry<String, List<Student>> entry : studentsBySemester.entrySet()) {
            int totalEnrollments = entry.getValue().stream()
                .mapToInt(s -> s.getRegisteredCourses().size())
                .sum();
            trends.put(entry.getKey(), totalEnrollments);
        }
        
        return trends;
    }
}
