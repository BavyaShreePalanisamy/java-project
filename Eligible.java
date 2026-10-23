

import java.util.*;
class Student {
    String name;
    double marks, income;
    boolean eligible;
    Student(String n, double m, double i) {
        name = n;
        marks = m;
        income = i;
    }
}
public class Main {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        
        list.add(new Student("A", 85, 150000));
        list.add(new Student("B", 55, 100000));
        list.add(new Student("C", 90, 250000));
        
        for (Student s : list) {
            if (s.marks >= 60 && s.income <= 200000)
                s.eligible = true;
        }
        
        System.out.println("Shortlisted Students:");
        for (Student s : list) {
            if (s.eligible)
                System.out.println(s.name + " - " + s.marks);
        }
    }
}

