import java.util.Scanner;
//Write a program in to read three values from user and find out the minimum number from those three values and show the result to the user. This program can be written in two different ways try to think and write three different variations?

public class q3 {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        sc.close();
        int  min = Math.min(a, Math.min(b,c));
        System.out.println("Minimum number is: " + min);

        int min2 = a;
        if(b<min2){
            min2=b;
        }
        if(c<min2){
            min2=c;
        }
        System.out.println("Minimum number is: " + min2);

        int arr[]={a,b,c};
        int min3 = arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min3){
                min3=arr[i];
            }
        }
        System.out.println("Minimum number is: " + min3);
    }
}
