package identifier;
public class StudentInfo {
    public String showStudentInfo(String name, int age, double gpa) {
        return "Name: " + name + "\n" +
               "Age : " + age + "\n" +
               "GPA : " + gpa + "\n";
    }

    // Tambahan untuk test manual
    public static void main(String[] args) {
        StudentInfo s = new StudentInfo();
        System.out.println(s.showStudentInfo("Alice", 20, 3.75));
    }
}


