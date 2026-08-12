/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package student;
import java.util.ArrayList;
import java.util.Scanner;


public class StudentClass {
    //Variables to store student information
    private String id;
    private String name;
    private int age;
    private String email;
    private String course;
    
    //Constructor
    public StudentClass(String id, String name, int age, String email, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.course = course;
    }
    
    //Getter methods for retrieving student information
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    
    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }
    
     //Method to save student details
    public static void saveStudent(ArrayList<Student> studentList, Student student) {
        studentList.add(student);
        System.out.println("Student details have been successfully saved!");
    }

     //Method to search for a student by ID
    public static Student searchStudent(ArrayList<Student> studentList, String studentId) {
        for (Student student : studentList) {
            if (student.getId().equals(studentId)) {
                return student;
            }
        }
        return null; //Student not found
    }
    
     //Method to delete a student by ID
    public static boolean deleteStudent(ArrayList<Student> studentList, String studentId) {
        for (Student student : studentList) {
            if (student.getId().equals(studentId)) {
                studentList.remove(student);
                return true; //Student was deleted
            }
        }
        return false; //Student not found
    }
    
    //Method to generate a student report
    public static void studentReport(ArrayList<Student> studentList) {
        if (studentList.isEmpty()) {
            System.out.println("No students found in the system.");
        } else {
            for (int i = 0; i < studentList.size(); i++) {
                Student student = studentList.get(i);
                System.out.println("STUDENT " + (i + 1));
                System.out.println("STUDENT ID: " + student.getId());
                System.out.println("STUDENT NAME: " + student.getName());
                System.out.println("STUDENT AGE: " + student.getAge());
                System.out.println("STUDENT EMAIL: " + student.getEmail());
                System.out.println("STUDENT COURSE: " + student.getCourse());
                
            }
        }
    }
    
    //Method to exit the application
    public static void exitStudentApplication() {
        System.out.println("Exiting the application...");
        System.exit(0);
    }
    
    
}
