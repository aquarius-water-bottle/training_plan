import java.util.Scanner;
// Write a programa to print all armstrong numbers which are less then N. Armstrong number is a number that is equal to the sum of cubes of its digits. For example 0, 1, 153, 370, 371 and 407 are the Armstrong numbers.
public class q11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i=0; i<n; i++){
            int orgnum = i;
            int sum = 0;
            while(orgnum!=0){
                int digit=orgnum%10;
                sum+=digit*digit*digit;
                orgnum/=10;
            }
            if (sum==i){
                System.out.print(i+" ");
            }
        }
        sc.close();
    }
    
}
