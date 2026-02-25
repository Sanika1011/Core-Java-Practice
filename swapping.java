package Java_Basics_by_Priyankamaam;

import java.util.Scanner;

public class swapping {

	public static void main(String[] args) {
		//swapping using 3rd variable
		
//		int a = 10;
//		int b = 20;
		int temp;
//		System.out.println("a:"+ a + "  " +"b:"+ b);
//
//		temp = a; //temp=10
//		a = b; //a=20
//		b = temp; //b=10
//		System.out.println("a:"+ a +"  " + "b:"+ b);
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a: ");
		int a = sc.nextInt();
		System.out.println("enter b: ");
		int b = sc.nextInt();
		
		temp = a; //temp=10
		a = b; //a=20
		b = temp; //b=10
		
		System.out.println("a:"+ a +"  " + "b:"+ b);
		sc.close();
	}

}
