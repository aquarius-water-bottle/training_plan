import java.util.Scanner;


// Write a program in to read three values from user and find out the second maximum number from those three values and show the result to the user. This program can be written in two different ways try to think and write three different variations?
public class q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        sc.close();
        int max = a;
        int max2nd = a;
        if (b > max) {
            max2nd = max;
            max = b;
        } else if (b > max2nd) {
            max2nd = b;
        }
        if (c > max) {
            max2nd = max;
            max = c;
        } else if (c > max2nd) {
            max2nd = c;
        }
        System.out.println("Second maximum number is: " + max2nd);

        int maxm = Math.max(a, Math.max(b, c));

        int secondMax;

        if (a == maxm) {
            secondMax = Math.max(b, c);
        } 
        else if (b == maxm) {
            secondMax = Math.max(a, c);
        } 
        else {
            secondMax = Math.max(a, b);
        }

        System.out.println("Second maximum: " + secondMax);
    }
}