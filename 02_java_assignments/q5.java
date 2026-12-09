import java.util.Scanner;
//Write a program to read a number from the user and check and print all palindrom number between 1 and the number read from the user.
public class q5 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for (int i=1; i<=num; i++){
            int reversedNum = 0;
            int temp=i;
            while(temp > 0){
                int digit = temp%10;
                reversedNum = reversedNum*10 + digit;
                temp = temp/10;
                
            }
            if(i == reversedNum){
                System.out.println(i + " is a palindrome.");
            }

        }
        sc.close();
    }

    }
    

