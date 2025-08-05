package com.studentregistration.util;

import com.studentregistration.model.Course;
import com.studentregistration.model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static final String STUDENTS_FILE = "students.dat";
    private static final String COURSES_FILE = "courses.dat";
    
    public static void saveStudents(List<Student> students) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(STUDENTS_FILE))) {
            oos.writeObject(students);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @SuppressWarnings("unchecked")
    public static List<Student> loadStudents() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(STUDENTS_FILE))) {
            return (List<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
    
    public static void saveCourses(List<Course> courses) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(COURSES_FILE))) {
            oos.writeObject(courses);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @SuppressWarnings("unchecked")
    public static List<Course> loadCourses() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(COURSES_FILE))) {
            return (List<Course>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return getDefaultCourses();
        }
    }
    
    private static List<Course> getDefaultCourses() {
        List<Course> courses = new ArrayList<>();
        courses.add(new Course("CS101", "Introduction to Programming", "Dr. Smith", 3, "Mon/Wed 9:00-10:30"));
        courses.add(new Course("CS201", "Data Structures", "Dr. Johnson", 4, "Tue/Thu 11:00-12:30"));
        courses.add(new Course("CS301", "Database Management", "Dr. Brown", 3, "Mon/Wed 2:00-3:30"));
        courses.add(new Course("CS401", "Software Engineering", "Dr. Davis", 4, "Tue/Thu 3:30-5:00"));
        courses.add(new Course("MATH201", "Discrete Mathematics", "Dr. Wilson", 3, "Mon/Wed/Fri 10:00-11:00"));
        courses.add(new Course("PHYS101", "Physics I", "Dr. Taylor", 4, "Tue/Thu 9:00-10:30"));
        return courses;
    }
    
    public static Student authenticateStudent(String username, String password) {
        List<Student> students = loadStudents();
        return students.stream()
                .filter(s -> s.getUsername().equals(username) && s.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }
    
    public static boolean registerStudent(Student student) {
        List<Student> students = loadStudents();
        if (students.stream().anyMatch(s -> s.getUsername().equals(student.getUsername()))) {
            return false; // Username already exists
        }
        students.add(student);
        saveStudents(students);
        return true;
    }
    
    public static void updateStudent(Student updatedStudent) {
        List<Student> students = loadStudents();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getUsername().equals(updatedStudent.getUsername())) {
                students.set(i, updatedStudent);
                break;
            }
        }
        saveStudents(students);
    }
}
