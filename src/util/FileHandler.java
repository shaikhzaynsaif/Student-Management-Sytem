package util;

import models.Student;

import java.io.*;
import java.util.*;

public class FileHandler {

    public static void exportToCSV(List<Student> students, String fileName) {
        try (PrintWriter writer = new PrintWriter(new File(fileName))) {
            writer.println("ID,Name,Age,Average");
            for (Student s : students) {
                writer.println(s.getId() + "," + s.getName() + "," + s.getAge() + "," + s.calculateAverage());
            }
            System.out.println("✅ Exported successfully to " + fileName);
        } catch (IOException e) {
            System.out.println("❌ Error writing to file: " + e.getMessage());
        }
    }
}
