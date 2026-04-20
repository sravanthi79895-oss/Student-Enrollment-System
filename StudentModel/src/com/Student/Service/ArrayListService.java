package com.Student.Service;

import java.util.ArrayList;

import com.Student.model.Student;


public class ArrayListService {
	
	 public ArrayList<Student> getStudents() {
	        ArrayList<Student> list = new ArrayList<>();

	        list.add(new Student(101, "Sravanthi", "Java"));
	        list.add(new Student(102, "Swathi", "Python"));
	        list.add(new Student(103, "Pavan", "C++"));
	        list.add(new Student(104, "Ram", "Java"));
	        list.add(new Student(105, "Vanaja", "Python"));

	        System.out.println("--- ArrayList ---");
	        for (Student s : list) {
	            System.out.println(s);
	        }

	        return list;
	    }
	
	

}
