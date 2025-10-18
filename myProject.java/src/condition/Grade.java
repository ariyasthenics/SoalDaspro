package condition;
public class Grade {

    // Method untuk menentukan grade berdasarkan nilai
    public String getGrade(int score) {
        String grade;

        // Gunakan if-else sesuai instruksi
        if (score >= 90) {
            grade = "A";
        } else if (score >= 75) {
            grade = "B";
        } else if (score >= 60) {
            grade = "C";
        } else {
            grade = "F";
        }

        // Kembalikan hasil dalam format yang diminta oleh test
        return "Grade: " + grade;
    }
}
