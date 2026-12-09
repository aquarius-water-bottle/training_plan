import java.util.Scanner;
//Write a program to print a Fibonacci series where until we reach a number N i.e. all the printed numbers should be less than N. In Fibonacci series sum of nth term is sum of n-1 and n-2 th term
public class q8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int arr[]= new int[n/2];
        arr[0]=0;
        arr[1]=1;
        System.out.print(arr[0]+" "+arr[1]+" ");
        for (int i=2;i<n;i++){
            arr[i]=arr[i-1]+arr[i-2];
            if (arr[i]>=n){
                break;
            }
            else{
                System.out.print(arr[i]+" ");
            }
        }
        sc.close();
    }
    
}
