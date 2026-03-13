package com.klu.Skill4;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int studentId;
    private String name;
	private String course;
    private int year;

    // Constructor Injection
    public Student(
            @Value("102") int studentId,
            @Value("Mammu") String name,
            @Value("Spring Boot") String course,
            @Value("1") int year) {

        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
    }


	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setCourse(String course) {
		this.course = course;
	}


	public void setYear(int year) {
		this.year = year;
	}


	public void display() {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Course     : " + course);
        System.out.println("Year       : " + year);
    }
}