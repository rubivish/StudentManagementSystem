package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Student> studentList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in); // Made static

    public static void main(String[] args) {
        System.out.println("******Student Management System*******");
        System.out.println("******Welcome*******");

        boolean exit = false;
        
        // Added while loop so the app doesn't close after one action
        while (!exit) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Register a student");
            System.out.println("2. Find a student with student ID");
            System.out.println("3. List all student Information");
            System.out.println("4. List student Info in sorting order");
            System.out.println("5. Exit");

            int option = scanner.nextInt();
            switch (option) {
                case 1: enrollStudent(scanner); break;
                case 2: 
                    System.out.println("Enter Student ID to search:");
                    findStudentId(scanner.next()); // Called the ID search logic
                    break;
                case 3: printAllStudentData(); break;
                case 4: sortByName(); break;
                case 5: exit = true; break;
                default: System.err.println("Invalid option... Enter 1-5");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void enrollStudent(Scanner scanner2) {
        System.out.println("Enter student name:");
        String name = scanner2.next();
        System.out.println("Enter student age:");
        int age = scanner2.nextInt();
        System.out.println("Enter student Id:");
        String id = scanner2.next();

        // Fixed constructor call (assuming name, age, id order)
        Student newStudent = new Student(name, age, id);
        studentList.add(newStudent);

        while (true) {
            System.out.println("Enter course name (or type 'done'):");
            String course = scanner.next();
            if (course.equalsIgnoreCase("done")) break;
            newStudent.enrollCourse(course);
        }
        newStudent.printStudentInfo();

    }
    private static void sortByName() {
     //   studentList.sort((s1, s2) -> s1.getName().compareTo(s2.getName()));
    	Comparator<Student> studentNameCoparator = (o1, o2) -> o1.getName().compareTo(o2.getName());
		Collections.sort(studentList, studentNameCoparator);
        printAllStudentData();
    }
    public void exit() {
    	System.exit(0);
    }

    private static void printAllStudentData() {
    	if(studentList.size()>0) {
    	System.out.println("***********Print All Studnet Data**********");
        for (Student student : studentList) {
        	student.printStudentInfo();
        }
    	System.out.println("*********************");
    	}
        else {
        	System.err.println("This list is Empty!! No Student record is found");
        }
    }

    public static void findStudentId(String string) {
    	Student studentFound = null;
    	System.out.println("Enter the Student Id");
    	String studentId1 = scanner.next();
        try {
        	studentFound =  studentList.stream().filter(studenet -> studenet.getStudentId().equalsIgnoreCase(studentId1))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No Data found!!!"));
        } catch (RuntimeException e) {
            System.err.println("Student Id " + studentId1 + " not found !!");
        }
        studentFound.printStudentInfo();
    }
}
