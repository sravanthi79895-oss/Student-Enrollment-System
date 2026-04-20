package com.Student.Service;

import java.util.LinkedHashSet;
import java.util.ArrayList;
import com.Student.model.Student;

public class LinkedHashSetService {
	
	public void getLinkedSet(ArrayList<Student> list) {
        LinkedHashSet<Student> set = new LinkedHashSet<>(list);

        System.out.println("\n--- LinkedHashSet ---");
        for (Student s : set) {
            System.out.println(s);
        }
    }

}
