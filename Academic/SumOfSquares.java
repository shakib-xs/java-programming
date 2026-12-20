// 1^2+3^2+.....+50^2 sum value

public class SumOfSquares {
    public static void main(String[] args) {

        int sum = 0;
        for (int i = 1; i <= 50; i += 2) {
            sum = sum + (i * i);
        }

        System.out.println("Sum = " + sum);
    }
}