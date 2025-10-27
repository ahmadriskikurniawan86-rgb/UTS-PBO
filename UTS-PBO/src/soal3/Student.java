package soal3;

import java.util.ArrayList;

// Soal 3: Aggregation
// Aggregation = hubungan "has-a" dimana objek Student memiliki daftar Course,
// tetapi Course dapat berdiri sendiri tanpa Student.

public class Student {
    private String name;
    private String studentId;
    private ArrayList<Course> courses = new ArrayList<>();

    public Student(String name, String studentId) {
        this.name = name;
        this.studentId = studentId;
    }

    public void addCourse(Course c) {
        courses.add(c);
    }

    public void showCourses() {
        System.out.println("Mahasiswa: " + name);
        System.out.println("Daftar Mata Kuliah:");
        for (Course c : courses) {
            c.displayCourseInfo();
        }
    }
}

// Class Diagram sederhana:
// Student 1 --- * Course
// (Artinya satu Student dapat memiliki banyak Course)
