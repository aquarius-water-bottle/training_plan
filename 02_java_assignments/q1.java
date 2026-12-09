import java.util.Scanner;
public class q1 {
    // Write a program in to read three values from user and find out the maximum number from those three values and show the result to the user. This program can be written in three different ways try to think and write three different variations?
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        sc.close();
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        System.out.println("Maximum number is: " + max);

        // method 2
        int arr [] = {a,b,c};
        int max2 = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max2) {
                max2 = arr[i];
            }
        }
        System.out.println("Maximum number is: " + max2);

        // method 3
        int max3 = Math.max(a, Math.max(b, c));
        System.out.println("Maximum number is: " + max3);
    }
}
