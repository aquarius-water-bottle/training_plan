import java.util.Scanner;
public class lec4_3 {
    public static void main (String[] args) {
        Scanner sc  = new Scanner(System.in);
        do{
            
            System.out.print("Enter the number 0 or 1: ");
            int n = sc.nextInt();
            if(n==0){
                break;
            }
            else if(n==1){
                System.out.print("Enter marks: ");
                int marks = sc.nextInt();
                if (marks >= 90 && marks <= 100){
                    System.out.println("Good");
                } else if (marks <= 89 && marks >= 60){
                    System.out.println("Also good");
                } else if (marks <= 59 && marks >= 0){
                    System.out.println("good as well");
                } else {
                    System.out.println("invalid score");
                }
        
            }
            else{
                System.out.println("invalid input");
            }
            

        } while(true);
        sc.close();
        

    }
}
