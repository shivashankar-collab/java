package scsccnew;
import java.util.Scanner;
public class Primenumber {
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the number: ");
		int num = sc.nextInt();
		if (num <= 1) {
			System.out.println("invalid input ");
		}
		if (num %2 == 0) {
			System.out.println("number is even");
		}
		else {
			System.out.println("number is odd");
		}
		sc.close();
	}

}
