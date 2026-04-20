package com.Student.main.MainApp;

import com.Student.Service.*;
import com.Student.model.Student;

import java.util.ArrayList;
import java.util.HashSet;


public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayListService arrayService = new ArrayListService();
        ArrayList<Student> list = arrayService.getStudents();

        DuplicateService duplicateService = new DuplicateService();
        duplicateService.addStudent(list, new Student(111, "Mani", "ML")); 
        duplicateService.addStudent(list, new Student(112, "Raj", "ML")); 

        LinkedListService linkedService = new LinkedListService();
        linkedService.process(list);

        HashSetService hashService = new HashSetService();
        HashSet<Student> set = hashService.getSet(list);

        LinkedHashSetService linkedHashService = new LinkedHashSetService();
        linkedHashService.getLinkedSet(list);

        IteratorService iteratorService = new IteratorService();
        iteratorService.traverse(set);
    }
		
		
		
		


	}

