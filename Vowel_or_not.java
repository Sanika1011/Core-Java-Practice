package Basics_by_JanhaviMaam;

import java.util.Scanner;

public class Vowel_or_not {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any character: ");
		char ch = sc.next().charAt(0);
		
//		if(ch=='A' || ch=='a' ||ch=='E' || ch=='e' || ch=='I' || ch=='i' ||ch=='O' || ch=='o' ||ch=='U' || ch=='u') 
//		{
//			System.out.println("it's Vowel");
//		}
//		else
//		{
//			System.out.println("Not Vowel");
//		}

		if(ch>='0' && ch<='9')
		{
			System.out.println("Its a digit.");
		}
		else if(ch>='A' && ch<='Z')
		{
			System.out.println("Its capital case character.");
		}
		else if(ch>='a' && ch<='z')
		{
			System.out.println("Its lower case character.");
		}
		else
		{
			System.out.println("Its special character.");
		}
		
	}

}
