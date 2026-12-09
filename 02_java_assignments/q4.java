import java.util.Scanner;
//Write a program to read a number from the user and show message if the number is palindrom or not. A palindrom number is a number which is similar if read from both sides e.g. 1221.
public class q4 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int originalNum = num;
        int reversedNum = 0;
        while(num > 0){
            int digit = num%10;
            reversedNum = reversedNum*10 + digit;
            num = num/10;
            
        }
        if(originalNum == reversedNum){
            System.out.println("The number is a palindrome.");
        } else {
            System.out.println("The number is not a palindrome.");
        }
        sc.close();

    }
    
}
