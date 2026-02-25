package Basics_by_JanhaviMaam;

import java.util.Scanner;

public class Switch_case {

	public static void main(String[] args) 
	{		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter any char: ");
//		char ch = sc.next().charAt(0);
		
		//break=> takes out the control from the statement
		//if not using break, the matching condition will get executed but the next stmt to that will also get executed
//		switch(ch)
//		{
//		case 'A':System.out.println("It's vowel.");break;
//		case 'E':System.out.println("It's vowel.");
//		case 'I':System.out.println("It's vowel.");
//		case 'O':System.out.println("It's vowel.");break;
//		case 'U':System.out.println("It's vowel.");break;
//		default : System.out.println("Not vowel.");
		
		//cases in group
//		case 'A':case 'E':case 'I':case 'O':case 'u':
//			System.out.println("its vowel");break;
//		default:System.out.println("Not vowel");
//		}
		
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number(0-9): ");
		int num=sc.nextInt();
		
		switch(num)
		{
		case 0:System.out.println("Zero");break;
		case 1:System.out.println("One");break;
		case 2:System.out.println("Two");break;
		case 3:System.out.println("Three");break;
		case 4:System.out.println("Four");break;
		case 5:System.out.println("Five");break;
		case 6:System.out.println("Six");break;
		case 7:System.out.println("Seven");break;
		case 8:System.out.println("Eight");break;
		case 9:System.out.println("Nine");break;
		default:System.out.println("no match");
		}
	}

}
