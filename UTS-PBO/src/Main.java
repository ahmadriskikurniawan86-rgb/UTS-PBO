public class Main {
    public static void main(String[] args) {
        System.out.println("\n==== SOAL 1: CLASS & OBJECT ====");
        soal1.Course c1 = new soal1.Course("Pemrograman Java", 3, "Pak Budi");
        c1.displayInfo();

        System.out.println("\n==== SOAL 2: ENCAPSULATION ====");
        soal2.Course c2 = new soal2.Course("Basis Data", 4, "Bu Sari");
        c2.setCredit(-2); // contoh validasi gagal
        c2.setCredit(4); // contoh validasi benar
        c2.displayInfo();

        System.out.println("\n==== SOAL 3: AGGREGATION ====");
        soal3.Student s1 = new soal3.Student("Riski", "22001");
        soal3.Course course1 = new soal3.Course("PBO", 3);
        soal3.Course course2 = new soal3.Course("Basis Data", 4);
        s1.addCourse(course1);
        s1.addCourse(course2);
        s1.showCourses();

        System.out.println("\n==== SOAL 4: INHERITANCE & POLYMORPHISM ====");
        soal4.Person[] people = {new soal4.Student(), new soal4.Lecturer()};
        for (soal4.Person p : people) {
            p.introduce();
        }

        System.out.println("\n==== SOAL 5: ABSTRACT CLASS & INTERFACE ====");
        soal5.Exam exam = new soal5.Exam(90);
        soal5.Assignment tugas = new soal5.Assignment(78);

        System.out.println("Nilai Akhir Ujian: " + exam.calculateFinalScore());
        System.out.println("Grade Ujian: " + exam.getGrade());

        System.out.println("Nilai Akhir Tugas: " + tugas.calculateFinalScore());
        System.out.println("Grade Tugas: " + tugas.getGrade());

        System.out.println("\n==== PROGRAM SELESAI ====");
    }
}
