import java.util.Scanner;

public class Solution_3 {

    // 3) Write down the program to reverse the given number using loops.

    // Input = 876


    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = obj.nextInt();

        if (num > 0)
            System.out.println("Output = Positive");
        else if (num < 0)
            System.out.println("Output = Negative");
        else
            System.out.println("Output = Zero");
    }
}


// Output =678