import java.util.*;
public class lec2 {
    
    public static void main(String[] args) {

        int age = 23;
        boolean isAdult = age >= 18;
        long killers = 100000L;
        float hirePrice = 19.99f;
        char killer_code = 'J';
        String killer_name = "James Wick";
        String killer_characteristics = new String("No Failures");
        final float PI = 3.14f;

        Scanner sc = new Scanner(System.in);
        int radius = sc.nextInt();
        float area = PI* radius*radius;
        System.out.println("Area of Circle is: " + area);

        Scanner sc1 = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int number = sc1.nextInt();
        System.out.println(number);
        System.out.println(number*2);
        System.out.println(number*3);
        System.out.println(number*4);
        System.out.println(number*5);
        System.out.println(number*6);
        System.out.println(number*7);
        System.out.println(number*8);
        System.out.println(number*9);
        System.out.println(number*10);


    }
}
