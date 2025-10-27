package soal3;

public class Course {
    String courseName;
    int credit;

    public Course(String courseName, int credit) {
        this.courseName = courseName;
        this.credit = credit;
    }

    public void displayCourseInfo() {
        System.out.println("- " + courseName + " (" + credit + " SKS)");
    }
}
