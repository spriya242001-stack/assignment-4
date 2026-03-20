package ArraysTest;

import java.util.HashMap;
import java.util.Scanner;

public class StudentTest {

    HashMap<String, Integer> Student = new HashMap<>();

 
    public void addStudent(String name, int grade) {
        Student.put(name, grade);
        System.out.println("Student added");
    }

 
    public void removeStudent(String name) {
        if (Student.containsKey(name)) {
        	Student.remove(name);
            System.out.println("Student removed");
        } else {
            System.out.println("Student not found");
        }
    }


    public void displayGrade(String name) {
        if (Student.containsKey(name)) {
            System.out.println(name + " grade is: " + Student.get(name));
        } else {
            System.out.println("Student not found");
        }
    }

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        StudentTest st = new StudentTest();

        st.addStudent("priya", 1);
        st.addStudent("niru", 2);

        st.displayGrade("priya");

        st.removeStudent("niru");
    }
}