package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public Student(String name, int age, String studentId) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentid(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>();// Initialization of course
		}
	}

	private boolean validateStudentid(String studentId) {
		String studentIdRegex = "S-[0-9]+$";
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if (studentIdMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Student Id!! Please enter correct format id ex: S-123");
		}
		return false;

	}

	public void enrollCourse(String course) {
		// if(enrillCourse course)
		if (validateEnrollCourse(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student is erolled to " + course + " successfully!");
			} else {
				System.err.println(
						"Student is already enrolled to the course " + course + " Please choose another course");

			}
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

	public void printStudentInfo() {
		System.out.println("*********Student Info***********!");
		System.out.println("Student name: " + name);
		System.out.println("Student age: " + age);
		System.out.println("Student idstudentId: " + name);
		System.out.println("Student course: " + courses + "");

	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	// Validation Method
	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35) {
			return true;

		} else {
			System.err.println("Invalid age!! Age needs to be between 19 to 35");
		}
		return false;

	}

	public boolean validateName(String name) {
		/*
		 * String nameRegex = "^[a-zA-Z\\s]+$"; Pattern namePattern =
		 * Pattern.compile(nameRegex); Matcher nameMatcher = namePattern.matcher(name);
		 * if(nameMatcher.matches()) { return true; } else {
		 * System.err.println("Invalid Name!! Please enter alphabet only"); return
		 * false; }
		 */
		/*
		 * if (name == null) { return false; }
		 */
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);

		if (nameMatcher.matches()) {
			return true;
		} else {
			return false;
		}
	}

	public boolean validateEnrollCourse(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("Selenium") || course.equalsIgnoreCase("Cypress")
				|| course.equalsIgnoreCase("DBMS")) {
			return true;

		} else {
			System.err.println(
					"Invalid course!! please select valid courses from the list - [java, Selenium, Cypress, DBMS]");

			return false;
		}
	}

}
