package Java_Basics_by_Priyankamaam;

import java.util.Scanner;

public class Menu_driven {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
		System.out.println("Index -> \n1)Harshad number \n2)Factorial number \n3)sum of digit \n4)Exit");

		System.out.println("Enter your choice: ");
		choice =sc.nextInt();
		
		switch(choice)
		{
		case 1:
			System.out.println("enter number: ");
			int num1=sc.nextInt();
			int rem;
			int sum=0;
			int temp=num1;
			while(num1>0)
			{
				rem=num1%10;
				sum=sum+rem;
				num1=num1/10;
			}
			if(temp%sum==0)
			{
				System.out.println("Harshad number.");
			}
			else
			{
				System.out.println("Not harshad number.");
			}
			break;
		case 2:
			System.out.println("enter number: ");
			int num2=sc.nextInt();
			int fact=1;
			for(int i=1;i<=num2;i++)
			{
				fact = fact*i;
			}
			System.out.println("Factorial of number is: "+fact);
			break;
		case 3:
			System.out.println("enter number: ");
			int num3=sc.nextInt();
			int sum1=0;
			while(num3>0)
			{
				rem=num3%10;
				sum1=sum1+rem;
				num3=num3/10;
			}
			System.out.println("Sum of digit is: "+sum1);
			break;
		case 4 :
			System.out.println("Exit...!");
			break;
		default:
			System.out.println("Invalid input");
		}
		}while(choice!=4);
	}

}
