package condition;

public class dayOfWeek {

    // Method untuk menentukan nama hari berdasarkan angka
    public String getDayName(int dayNumber) {
        String dayName;

        // Implementasi menggunakan switch-case sesuai instruksi
        switch (dayNumber) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Unknown";
                break;
        }

        return "Day: " + dayName;
    }
}
