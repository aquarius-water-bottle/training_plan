import java.util.Scanner;   
// Write a program to reduce a number to a single digit. Make a sum of each digit until the final sum is reduced to a single digit.
public class q12 {
    public static void main(String[] args) {    
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        while(n>9){
            int sum=0;
            while(n>0){
                sum+=n%10;
                n/=10;
            }
            n=sum;
        }
        System.out.println(n);
        sc.close();
    }
    
}
