/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package student;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;


public class Student {

    
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       ArrayList<Student> studentList = new ArrayList<>();
       int option;
       
       //Main loop for the menu
       while (true) {
           System.out.println("MENU");
           System.out.println("1.Capture a new student");
           System.out.println("2.Search for a new student");
           System.out.println("3.Delete a student");
           System.out.println("4.View student report");
           System.out.println("5.Exit");
           System.out.print("Enter your option: ");
           
           try{
               option = scanner.nextInt();
               scanner.nextLine(); //Consume newLine
               
               switch(option) {
                   case 1: //Capture a new student
                       captureStudent(scanner, studentList);
                       break;
                   case 2: //Search for a student
                       searchStudent(scanner, studentList);
                       break;
                   case 3: //Delete a student
                       deleteStudent(scanner, studentList);
                       break;
                   case 4: //View student report
                       Student.studentReport(studentList);
                       break;
                   case 5: //Exit
                       Student.exitStudentApplication();
                       break;
                   default:
                       System.out.println("Invalid option! Please select a valid option.");
                       break;
                       
               }
           } catch (InputMismatchException e) {
               System.out.println("Invalid input! Please enter a number");
               scanner.nextLine(); //Consume the invalid input
           }
       }
    }
    
    //Method to capture a new student
    private static void captureStudent(Scanner scanner, ArrayList<Student> studentList){
        System.out.println("CAPTURE A NEW STUDENT");
        System.out.println("**************************");
        System.out.print("Enter the student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter the student name: ");
        String name = scanner.nextLine();
        
        int age = 0;
        while (true) {
            System.out.print("Enter the student age: ");
            try {
                age = scanner.nextInt();
                if (age >= 16) {
                    break;
                }else {
                    System.out.println("You have entered an Incorrect student age!!");
                }
            } catch (InputMismatchException e) {
                System.out.println("You have enetered an Incorrect student age!!");
                scanner.nextInt(); //Consume the invalid input
            }
        }
        scanner.nextLine(); //Consume newLine
        
        System.out.print("Enter your student email: ");
        String email = scanner.nextLine();
        System.out.print("Enter the student course: ");
        String course = scanner.nextLine();
        
        Student student = new Student(id, name, age, email, course);
        Student.saveStudent(studentList, student);
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
        if (!input.equals("1")) {
            Student.exitStudentApplication();
        }
    }
    
    //Method to search for a student 
    private static void searchStudent(Scanner scanner, ArrayList<Student> studentList) {
        System.out.print("Enter the student ID to search: ");
        String studentId = scanner.nextLine();
        Student student = Student.searchStudent(studentList, studentId);
        
        if (student != null) {
        System.out.println("STUDENT ID: " + student.getId());
        System.out.println("STUDENT NAME: " + student.getName());
        System.out.println("STUDENT AGE: " + student.getAge());
        System.out.println("STUDENT EMAIL: " + student.getEmail());
        System.out.println("STUDENT COURSE: " + student.getCourse());
    } else {
            System.out.println("Student with student ID: " + studentId + "was not found!"); 
        }
        
        System.out.println("Enter (1) to lauch menu or any other key to exit");
        String input = scanner.nextLine();
        if (!input.equals("1")) {
            Student.existStudentApplication();
        }
    }
    
    //Method to delete a student
    private static void deleteStudent(Scanner scanner, ArrayList<Student> studentList) {
        System.out.print("Enter the student ID to delete: ");
        String studentId = scanner.nextLine();
        System.out.print("Are you sure you want to delete student" + studentId + "from the system? yes (y) to delete:");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("y")) {
            boolean isDeleted = Student.deleteStudent(studentList, studentId);
            if (isDeleted) {
                System.out.println("Student with Student ID: " + studentId + " WAS deleted!");
            } 
            
        }
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();
        if (!input.equals("1")) {
            Student.exitStudentApplication();
        }
    }

    private static void studentReport(ArrayList<Student> studentList) {
        
    }

    private static void exitStudentApplication() {
        
    }



    static void saveStudent(ArrayList<Student> studentList, Student student) {
    }

    private static void existStudentApplication() {
         
    }


    static Student searchStudent(ArrayList<Student> studentList, String string) {
       
        return null;
       
    }

    static boolean deleteStudent(ArrayList<Student> studentList, String string) {
       
        return false;
       
    }

    Student(String id, String name, int age, String email, String course) {
       
    }

    Object getId() {
       
        return null;
       
    }

    String getName() {
       
        return null;
       
    }

    String getAge() {
         
        return null;
         
    }

    String getEmail() {
        
        return null;
        
    }

    String getCourse() {
       
        return null;
       
    }
}





