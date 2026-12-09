import java.util.Scanner;
// Write a program to print the N numbers which are in fibonacci series as well as prime number. A prime number is a number which can be divided only by 1 and the number itself.
public class q9 {
    public static boolean isPrime(int num){
        for(int i=2;i<=num/2;i++){
            if (num%i==0){
                return false;
            }
        }
        return true;
    } 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int arr[]= new int[n/2];
        arr[0]=0;
        arr[1]=1;
        System.out.print(arr[0]+" "+arr[1]+" ");
        for (int i=2;i<n;i++){
            arr[i]=arr[i-1]+arr[i-2];
            if (arr[i]<=n && isPrime(arr[i])){
                System.out.print(arr[i]+" ");
            }
            else{
                break;
            }
        }
        sc.close();
    }
}
