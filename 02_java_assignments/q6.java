import java.util.Scanner;
//Write a program to read a number N from the user and print N palindrom numbers.
public class q6 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        int originalNum = 1;

        while(count<n){
            int reversedNum = 0;
            
            int temp=originalNum;
            while(temp > 0){
                int digit = temp%10;
                reversedNum = reversedNum*10 + digit;
                temp = temp/10;
                
            }
            if(originalNum == reversedNum){
                count++;
                System.out.println(originalNum + " is a palindrome.");
            }
            originalNum++;

        }
        System.out.println("Total palindromes found: " + count);
        sc.close();
    }

}

