package soal1;

// Soal 1: Class dan Object
// Class = cetakan / blueprint dari objek.
// Object = hasil nyata dari class tersebut.
// Contoh: Class Course mewakili konsep mata kuliah,
// sedangkan objek c1 adalah Course tertentu.

public class Course {
    String courseName;
    int credit;
    String instructorName;

    // Constructor untuk menginisialisasi objek
    public Course(String courseName, int credit, String instructorName) {
        this.courseName = courseName;
        this.credit = credit;
        this.instructorName = instructorName;
    }

    // Method untuk menampilkan informasi Course
    public void displayInfo() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Credit: " + credit);
        System.out.println("Instructor: " + instructorName);
    }
}
