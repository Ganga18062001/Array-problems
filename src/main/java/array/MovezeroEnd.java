package array;

import java.util.Scanner;

public class MovezeroEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read size of array

        int N = sc.nextInt();


        int[] A = new int[N];

        // Read array elements
        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
        }

        // Function logic
        moveZerosToEnd(A, N);

        // Print result
        for (int i = 0; i < N; i++) {
            System.out.print(A[i] + " ");
        }

        sc.close();
    }

    static void moveZerosToEnd(int[] A, int N) {
        int index = 0;

        // Move non-zero elements forward
        for (int i = 0; i < N; i++) {
            if (A[i] != 0) {
                A[index++] = A[i];
            }
        }

        // Fill remaining positions with zero
        while (index < N) {
            A[index++] = 0;
        }
    }
}
