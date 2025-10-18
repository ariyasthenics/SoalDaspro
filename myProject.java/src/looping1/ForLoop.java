package looping1;

public class ForLoop {

    public int getNumbersAndSum(int maxNumber) {
        int sum = 0;

        // Gunakan perulangan for untuk menjumlahkan angka dari 1 sampai maxNumber
        for (int i = 1; i <= maxNumber; i++) {
            sum += i;
        }

        return sum;
    }
}
