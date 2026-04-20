package com.Student.Service;

import java.util.HashSet;
import com.Student.model.Student;
import java.util.ArrayList;

public class HashSetService {
	
	public HashSet<Student> getSet(ArrayList<Student> list) {
        HashSet<Student> set = new HashSet<>(list);

        System.out.println("\n--- HashSet ---");
        for (Student s : set) {
            System.out.println(s);
        }

        return set;
    }

}
