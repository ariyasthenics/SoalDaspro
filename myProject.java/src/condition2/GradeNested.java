package condition2;

public class GradeNested {

    // Method untuk menentukan grade berdasarkan mata pelajaran dan nilai
    public String getGradeInfo(String subject, int score) {
        String grade;
        String subjectName;

        if (subject.equals("Math")) {
            subjectName = "Math";

            if (score >= 90) {
                grade = "A";
            } else if (score >= 75) {
                grade = "B";
            } else {
                grade = "C";
            }

        } else if (subject.equals("English")) {
            subjectName = "English";

            if (score >= 85) {
                grade = "A";
            } else if (score >= 70) {
                grade = "B";
            } else {
                grade = "C";
            }

        } else {
            subjectName = "Unknown";
            grade = "N/A";
        }

        return "Subject: " + subjectName + ", Grade: " + grade;
    }
}
