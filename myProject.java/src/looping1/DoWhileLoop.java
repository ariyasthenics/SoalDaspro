package looping1;

public class DoWhileLoop {

    public int getOddNumbersAndSum(int maxNumber) {
        int sum = 0;
        int i = 1;

        // Gunakan do-while untuk menjumlahkan bilangan ganjil sampai maxNumber
        if (maxNumber <= 0) {
            return 0; // jika input 0 atau negatif, langsung kembalikan 0
        }

        do {
            if (i % 2 != 0) {  // hanya bilangan ganjil
                sum += i;
            }
            i++;
        } while (i <= maxNumber);

        return sum;
    }
}
