package Basics_by_JanhaviMaam;

import java.util.Scanner;

public class divisible_by_3_5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any num: ");
		int num = sc.nextInt();
		
		if(num%3==0)
		{
			if(num%5==0)
			{
				System.out.println("number divisible by 3 and 5");
			}
			else
			{
				System.out.println("number divisible by 3 not by 5");
			}
		}
		else
		{
			System.out.println("number divisible by 5 not by 3");
		}
	}

}
