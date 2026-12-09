import java.util.Scanner;
public class lec10_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]=new int[5];
        for(int i=0;i<5;i++){
            System.out.print("Enter no. : ");
            arr[i]=sc.nextInt();
        }
        sc.close();
        boolean isSorted=true;
        for(int i=0;i<4;i++){
            if (arr[i]>arr[i+1]){
                isSorted=false;
                break;
            }
        }
        if(isSorted){
            System.out.println("Array is sorted");
        }
        else{
            System.out.println("Array is not sorted");
        }
        
    }
}
