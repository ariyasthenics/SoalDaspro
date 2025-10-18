package looping2;

public class DoWhileLoopNested {

    public String getNumberTriangle(int max) {
        StringBuilder result = new StringBuilder();
        int i = 1;

        if (max <= 0) {
            return ""; // jika input 0 atau negatif, hasil kosong
        }

        do {
            int j = 1;
            do {
                result.append(j);
                j++;
            } while (j <= i);

            // tambahkan newline kecuali di baris terakhir
            if (i < max) {
                result.append("\n");
            }

            i++;
        } while (i <= max);

        return result.toString();
    }
}
