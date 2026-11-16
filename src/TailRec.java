public class TailRec {
    public static void main (String[] args) {
        System.out.println(factorial (100000, 1));
    }

    public static int factorial (int n, int acc) {
        if (n == 1) {
            return acc;
        }
        else {
            return factorial(n-1, n * acc);
        }
    }
}

