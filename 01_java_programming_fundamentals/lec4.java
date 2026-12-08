import java.util.Scanner;
public class lec4 {
    public static void main(String[] args) {
        System.out.print("enter n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        for(int i=1;i<=n;i++){
            if (i%2 == 0){
                System.out.println(i);
            }
        }

        for( ; ; ) {
            System.out.println("Think Vibes");
        }
        // Infinite loop explanation:
        // 1.Initialization: Empty (nothing happens).
        // 2.Condition: Empty (treated as true).
        // 3.Updation: Empty (nothing happens).
        // Since the condition is always treated as true, the loop never terminates on its own.
    }
}
