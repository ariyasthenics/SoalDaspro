package looping1;

public class WhileLoop {

    public int getEvenNumbersAndSum(int maxNumber) {
        int sum = 0;
        int i = 1;

        // Gunakan perulangan while untuk menjumlahkan bilangan genap hingga maxNumber
        while (i <= maxNumber) {
            if (i % 2 == 0) {  // hanya bilangan genap
                sum += i;
            }
            i++;
        }

        return sum;
    }
}
