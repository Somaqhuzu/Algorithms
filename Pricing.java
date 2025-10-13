import java.util.Scanner;

public class Pricing {
    static long f(long K) {
        long sum = 0;
        long j = 1;

        while (j < K) { 
            /*grouping j's giving out the same quotient
             * Decrease by Variable Constant
            */
            long q = K / j; //smallest j to give quotient q
            long nextJ = K / q;  // highest j where floor(K/j) == q

            long count = nextJ - j + 1;
            long rangeSum = (j + nextJ) * count / 2; // sum of j..nextJ

            sum += q * rangeSum;
            j = nextJ + 1;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long max = input.nextLong();
        input.close();

        long K = 1;
        while (true) {
            long cost = f(K);
            if (cost > max) break;
            K++;
        }
        System.out.println(K);
    }
}