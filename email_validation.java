package Basics_by_JanhaviMaam;

import java.util.Scanner;

public class email_validation {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Email: ");
		String id = sc.next();
		
		if(id.contains("@")) {
			System.out.println("@ is present in your email");
		}
		else
		{
			System.out.println("@ is not present in email");
		}
		sc.close();
	}

}