import java.util.Scanner;

public class q19 {
    public static int factori(int num){
        int fact=1;
        for(int i=1;i<=num;i++){
            fact=fact*i;
        }
        return fact;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        double sum=0;
        for (int i=1;i<=n;i++){
            if (i%2==0){
                sum=sum-(i/(double)factori(i));
            }
            else{
                sum=sum+(i/(double)factori(i));
            }  
            
        }
        System.out.println(sum);
        sc.close();
    }
    
}
