package Java_Basics_by_Priyankamaam;

import java.util.Scanner;

public class Harshad_number {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number: ");
		int num=sc.nextInt();
		int temp=num;
		int rem;
		int sum=0;
		while(num>0)
		{
			rem = num%10;
			sum = sum+rem;
			num = num/10;
		}
		System.out.println("sum is: "+sum);
		if(temp % sum == 0)
		{
			System.out.println("Harshad number.");
		}
		else
		{
			System.out.println("not");
		}

	}

}
