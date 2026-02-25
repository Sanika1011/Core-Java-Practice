package Java_Basics_by_Priyankamaam;

import java.util.*;

public class Menu_driven_code {

	public static void main(String[] args) 
	{
		int choice;
		int num;
		Scanner sc = new Scanner(System.in);
		do {
		System.out.println("Enter any number: ");
		num = sc.nextInt();

		System.out.println("Index : -");
		System.out.println("1.Even-odd \n2.Positive-negative \n3.Exit");

		System.out.println("Enter your choice: ");
		choice = sc.nextInt();


		switch(choice)
		{
		case 1:
			if(num%2==0)
			{
				System.out.println("Even");
			}
			else
			{
				System.out.println("Odd");
			}
			break;
		case 2:
			if(num>0)
			{
				System.out.println("Positive number");
			}
			else if(num<0)
			{
				System.out.println("Negative number");
			}
			else
			{
				System.out.println("Zero");
			}
			break;
		case 3:
			System.out.println("Exit.....");
			break;
		default :
			System.out.println("Invalid input.");
		}
		}while(choice!=3);
	}

}
