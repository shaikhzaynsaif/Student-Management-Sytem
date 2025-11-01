package service;

import models.Student;

import java.util.*;

public class StudentManager {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s) { students.add(s); }

    public void viewAll() {
        for (Student s : students)
            System.out.println(s);
    }

    public Student findById(int id) {
        for (Student s : students)
            if (s.getId() == id)
                return s;
        return null;
    }

    public boolean deleteStudent(int id) {
        Student s = findById(id);
        return s != null && students.remove(s);
    }

    public void updateStudent(int id, String newName, int newAge) {
        Student s = findById(id);
        if (s != null) {
            s.setName(newName);
            s.setAge(newAge);
        }
    }

    public List<Student> getAll() { return students; }
}
