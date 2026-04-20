package com.Student.Service;

import java.util.ArrayList;
import java.util.LinkedList;
import com.Student.model.Student;

public class LinkedListService {
	
	public LinkedList<Student> process(ArrayList<Student> list) {
        LinkedList<Student> linkedList = new LinkedList<>(list);

        linkedList.addFirst(new Student(109, "First", "AI"));
        linkedList.removeLast();

        System.out.println("\n--- LinkedList ---");
        for (Student s : linkedList) {
            System.out.println(s);
        }

        return linkedList;
    }

}
