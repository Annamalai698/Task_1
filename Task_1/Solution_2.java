import java.util.Scanner;

public class Solution_2 {

    // 2) Write a program that find a given number is negative or positive.

    // Input=123

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.print(" Enter value k: ");
        int k = obj.nextInt();

        for (int i = 1; i <= k; i++) {
            for (int j = 1; j <= k; j++) {
                if (j < i)
                    System.out.print((k - j + 1) + " ");
                else
                    System.out.print((k - i + 1) + " ");
            }
            System.out.println();
        }
    }
}

// Output=Positive