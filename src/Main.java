// WAP to check whether entered number is prime or not
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number : ");
        int a = sc.nextInt();
        int count = 0;

        if (a <= 1) {
            System.out.println("Number entered is either negative or zero or not a prime number");
        }

        else {
            for (int i = 2; i <= a / 2; i++) {
                if (a % i == 0) {
                    count++;
                    break;
                }
            }
            if (count == 0){
                System.out.println("is prime");
            }
            else{
                System.out.println("is not prime");
            }
        }
    }
}
