import java.util.*;

public class Main {

    // 1.
    static int sumSquares(int n) {
        if (n == 1) return 1;
        return n * n + sumSquares(n - 1);    }

    // 2.
    static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // 3.
    static int sumN(int n) {
        if (n == 1) return 1;
        return n + sumN(n - 1);
    }

    // 4.
    static int powerSum(int b, int n) {
        if (n == 0) return 1;
        return powerSum(b, n - 1) + (int)Math.pow(b, n);
    }

    // 5.
    static void reverseNumbers(int n, Scanner sc) {
        if (n == 0) return;
        int x = sc.nextInt();
        reverseNumbers(n - 1, sc);
        System.out.print(x + " ");
    }

    // 6.
    static void reverseStrings(int n, Scanner sc) {
        if (n == 0) return;
        String s = sc.nextLine();
        reverseStrings(n - 1, sc);
        System.out.println(s);
    }

    // 7.
    static void spiral(int[][] a, int top, int left, int bottom, int right, int num) {
        if (top > bottom || left > right) return;

        for (int i = left; i <= right; i++) a[top][i] = num++;
        for (int i = top + 1; i <= bottom; i++) a[i][right] = num++;
        for (int i = right - 1; i >= left; i--) a[bottom][i] = num++;
        for (int i = bottom - 1; i > top; i--) a[i][left] = num++;

        spiral(a, top + 1, left + 1, bottom - 1, right - 1, num);
    }

    // 8.
    static void generate(int n, int k, int pos, int[] arr) {
        if (pos == n) {
            for (int x : arr) System.out.print(x + " ");
            System.out.println();
            return;
        }

        for (int i = 1; i <= k; i++) {
            arr[pos] = i;
            generate(n, k, pos + 1, arr);
        }
    }

    // 9.
    static void permute(String s, int l, int r) {
        if (l == r) {
            System.out.println(s);
            return;
        }

        char[] arr = s.toCharArray();
        for (int i = l; i <= r; i++) {
            char temp = arr[l];
            arr[l] = arr[i];
            arr[i] = temp;

            permute(new String(arr), l + 1, r);

            temp = arr[l];
            arr[l] = arr[i];
            arr[i] = temp;
        }
    }

    // 10.
    static boolean isPowerOfTwo(int n) {
        if (n == 1) return true;
        if (n <= 0 || n % 2 != 0) return false;
        return isPowerOfTwo(n / 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("1: " + sumSquares(4));

        int[] arr = {1, 2, 3, 4};
        System.out.println("2: " + sumArray(arr, arr.length));

        System.out.println("3: " + sumN(5));

        System.out.println("4: " + powerSum(4, 3));

        // 5
        System.out.println("5: enter numbers:");
        reverseNumbers(3, sc);
        System.out.println();

        sc.nextLine();

        // 6
        System.out.println("6: enter strings:");
        reverseStrings(3, sc);

        // 7
        int n = 3;
        int[][] matrix = new int[n][n];
        spiral(matrix, 0, 0, n - 1, n - 1, 1);
        System.out.println("7:");
        for (int[] row : matrix) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }

        // 8
        System.out.println("8:");
        generate(2, 3, 0, new int[2]);

        // 9
        System.out.println("9:");
        permute("ABC", 0, 2);

        // 10
        System.out.println("10: " + isPowerOfTwo(8));
    }
}