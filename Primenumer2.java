package scsccnew;
import java.util.Scanner;
public class Primenumer2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        int count = 0;
        if (num <= 1) {
            System.out.println("Invalid input");
        } else {
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    count++;
                }
            }
            if (count == 0) {
                System.out.println("Number is Prime");
            } else {
                System.out.println("Number is Not Prime");
            }
        }
        sc.close();
    }
}