package array1;

public class Array1D {

    public String getArrayInfo(int[] numbers) {
        StringBuilder result = new StringBuilder();
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            result.append(numbers[i]);
            sum += numbers[i];
            // Tambahkan spasi kecuali di elemen terakhir
            if (i < numbers.length - 1) {
                result.append(" ");
            }
        }

        result.append("\nSum: ").append(sum);

        return result.toString();
    }
}
