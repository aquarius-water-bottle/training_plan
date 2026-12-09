import java.util.Scanner;

public class lec10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many names you want to enter: ");
        int n=sc.nextInt();
        sc.nextLine(); // Consume the newline character

        String[] names = new String[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter name: ");
            names[i]=sc.nextLine();
            
        }
        for(int i=0;i<n;i++){
            System.out.println("Hello "+names[i]);
        }
        sc.close();


    
    }
}
