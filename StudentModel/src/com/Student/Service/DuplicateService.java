package com.Student.Service;

import java.util.ArrayList;
import com.Student.model.Student;

public class DuplicateService {
	
	public void addStudent(ArrayList<Student> list, Student newStudent) {
        for (Student s : list) {
            if (s.getId() == newStudent.getId()) {
                System.out.println("Duplicate not added!");
                return;
            }
        }
        list.add(newStudent);
        System.out.println("Student added");
    }
}

