package models;

public class Student {
    private int id;
    private String name;
    private int age;
    private double[] marks;

    public Student(int id, String name, int age, double[] marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    // --- Getters ---
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public double[] getMarks() { return marks; }

    // --- Setters ---
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setMarks(double[] marks) { this.marks = marks; }

    // --- Logic ---
    public double calculateAverage() {
        double sum = 0;
        for (double m : marks) sum += m;
        return marks.length > 0 ? sum / marks.length : 0;
    }

    // --- toString for display ---
    @Override
    public String toString() {
        return "Student{" +
                "ID=" + id +
                ", Name='" + name + '\'' +
                ", Age=" + age +
                ", Average Marks=" + String.format("%.2f", calculateAverage()) +
                '}';
    }
}
