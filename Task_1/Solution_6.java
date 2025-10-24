import java.util.Scanner;

public class Solution_6 {

    // 6) Write a java program to print bellowed pattern ->i and j and k=>5

       
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = obj.nextInt();
        int rev = 0;

        while (num != 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }

        System.out.println("Reversed Number = " + rev);
    }
}

    //    55555

    //     54444

    //     54333

    //     54322

    //     54321