import java.util.Scanner;

public class Solution_4 {


// 4) Write a java program to Find the smallest number among three numbers.

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = obj.nextInt();

        System.out.print("Enter second number: ");
        int b = obj.nextInt();

        System.out.print("Enter third number: ");
        int c = obj.nextInt();

        int smallest;

        if (a < b && a < c)
            smallest = a;
        else if (b < c)
            smallest = b;
        else
            smallest = c;

        System.out.println("The smallest number is: " + smallest);
    }
}