/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package student;

import java.util.ArrayList;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.jupiter.api.BeforeEach;


public class StudentTest {
    private ArrayList<Student> studentList;
    private boolean isDeleted;
    
     @BeforeEach
    public void setUp() {
        //Initialize the student list before each test
        studentList = new ArrayList<>();
    }
    
    @Test
    public void testSaveStudent() {
        //Arrange
        Student student = new Student("10444", "M.Ceasar", 19, "mceasar@ymail.com", "disd");
        
        //Act
        Student.saveStudent(studentList, student);
        
        //Assert
        assertEquals(1, studentList.size());
        assertEquals("10444", studentList.get(0).getId());
    }
    
    @Test
    public void testSearchStudent() {
        //Arrange
        Student student = new Student("10444", "M.Ceasar", 19, "mceasar@ymail.com", "disd");
        studentList.add(student);
        
        //Act
        Student foundStudent = Student.searchStudent(studentList, "10444");
        
        //Assert
        assertNotNull(foundStudent);
        assertEquals("10444", foundStudent.getId());
        assertEquals("M.Ceasar", foundStudent.getName());
    }
    
    @Test
    public void testSearchStudent_studentNotFound() {
        //Arrange
        //No students added to the list
        
        //Act
        Student foundStudent = Student.searchStudent(studentList, "99999");
        
        //Assert
        assertNull(foundStudent);
    }
    
    @Test
    public void testDeleteStudent() {
        //Arrange
        Student student = new Student("10444", "M.Ceasar", 19, "mceasar@ymail.com", "disd");
        studentList.add(student);
        
        //Assert
        assertTrue(isDeleted);
        assertEquals(0, studentList.size());
    }
    
    @Test
    public void testDeleteStudent_StudentNotFound() {
        //Arrange
        //No students added to the list
        
        //Act
        boolean isDeleted = Student.deleteStudent(studentList, "99999");
        
        //Assert
        assertFalse(isDeleted);
    }
    
    @Test
    public void testStudentAge_StudentAgeInvalid() {
        //Arrange
        int validAge = 19;
        
        //Act & Assert
        assertTrue(validAge >= 16);
    }
    
    @Test 
    public void testStudentAge_StudentAgeInvalidCharacter() {
        //Arrange
        String invalidAge = "abc";
        
        //Act & Assert
        Integer.parseInt(invalidAge);
        }
    }
    
    
    

