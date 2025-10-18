package operator;

public class Number {

    public String getOperatorResults(int a, int b) {
        int sum = a + b;
        int product = a * b;
        boolean isEqual = (a == b);
        boolean logicalAnd = (a > 0 && b > 0);
        boolean logicalOr = (a < 0 || b > 0);

        // hasil akhir sesuai format yang diharapkan oleh test
        return "Sum: " + sum + "\n" +
               "Product: " + product + "\n" +
               "Is Equal: " + isEqual + "\n" +
               "Logical AND: " + logicalAnd + "\n" +
               "Logical OR: " + logicalOr;
    }

    // tambahan: biar bisa kamu jalankan manual tanpa JUnit
    public static void main(String[] args) {
        Number num = new Number();
        System.out.println(num.getOperatorResults(10, 5));
    }
}
