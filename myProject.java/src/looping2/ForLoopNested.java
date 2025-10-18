package looping2;

public class ForLoopNested {

    public String getGrid(int max) {
        StringBuilder result = new StringBuilder();

        // Gunakan nested for loop
        for (int i = 1; i <= max; i++) { // Loop baris
            for (int j = 1; j <= max; j++) { // Loop kolom
                result.append("Row ").append(i).append(" Col ").append(j);
                // Tambahkan newline kecuali di akhir output
                if (!(i == max && j == max)) {
                    result.append("\n");
                }
            }
        }
        return result.toString();
    }
}
