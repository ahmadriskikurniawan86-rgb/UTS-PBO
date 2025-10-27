package soal2;

// Soal 2: Encapsulation
// Encapsulation = melindungi data agar tidak diakses langsung dari luar class.
// Data diakses melalui getter/setter agar bisa divalidasi.

public class Course {
    private String courseName;
    private int credit;
    private String instructorName;

    public Course(String courseName, int credit, String instructorName) {
        this.courseName = courseName;
        setCredit(credit);
        this.instructorName = instructorName;
    }

    // Setter dengan validasi agar credit tidak negatif
    public void setCredit(int credit) {
        if (credit < 0) {
            System.out.println("Error: Credit tidak boleh negatif!");
        } else {
            this.credit = credit;
        }
    }

    public int getCredit() {
        return credit;
    }

    public void displayInfo() {
        System.out.println("Course: " + courseName);
        System.out.println("Credit: " + credit);
        System.out.println("Instructor: " + instructorName);
    }
}
