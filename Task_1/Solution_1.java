import java.util.Scanner;

public class Solution_1 {

    public static void main(String[] args) {

        // 1) Write a program to print the numbers from 10 to 50 using for loop/while loop.

        Scanner obj = new Scanner(System.in);

        System.out.println("Numbers from 10 to 50 :");

        for (int i = 10; i <= 50; i++) {
            System.out.print(i + " ");
        }

        System.out.println("Numbers from 10 to 50 :");

        int j = 10;
        while (j <= 50) {
            System.out.print(j + " ");
            j++;
        }
    }
}

// Output-Negative