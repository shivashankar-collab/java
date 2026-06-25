package scsccnew;
import java.util.Scanner;
public class Mathoper {
	   void add () {
		  Scanner sc = new Scanner(System.in);
		  System.out.println("enter the  first number:");
		   int a  = sc.nextInt();
		   System.out.println("enter the  second number:");
		   int b = sc.nextInt();
		   System.out.println("the sum of the number is : " + (a+b));
		   
	   }
	   void sub ( ) {
			  Scanner sc = new Scanner(System.in);
			  System.out.println("enter first  number:");
			   int a  = sc.nextInt();
			   System.out.println("enter second number:");
			   int b  = sc.nextInt();
			   System.out.println("the subtraction of the number is : " + (a-b));
		   }
	   void mul  ( ) {
			  Scanner sc = new Scanner(System.in);
			  System.out.println("enter first  number:");
			   int a  = sc.nextInt();
			   System.out.println("enter second number:");
			   int b  = sc.nextInt();
			   System.out.println("the subtraction of the number is : " + (a*b));
		   }
	   void div  ( ) {
			  Scanner sc = new Scanner(System.in);
			  System.out.println("enter first  number:");
			   int a  = sc.nextInt();
			   System.out.println("enter second number:");
			   int b  = sc.nextInt();
			   System.out.println("the subtraction of the number is : " + (a/b));
		   }
	   public static void main(String[] args) {
		   Mathoper M = new Mathoper();
		   M.add();
		   M.sub();
		   M.mul();
		   M.div();
	   }
}
