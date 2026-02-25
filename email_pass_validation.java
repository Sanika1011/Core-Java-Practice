package Basics_by_JanhaviMaam;

import java.util.Scanner;

public class email_pass_validation {

	public static void main(String[] args) {
		
//		String id = "sanika@gmail.com";
//		String pass = "sanika19";
//		
		Scanner sc = new Scanner(System.in);
		String id = "sanika@gmail.com";
		String pass = "sanika19";
		
		
		System.out.println("Enter Email: ");
		String uid = sc.next();

		System.out.println("Enter Password: ");
		String upass = sc.next();
		
		if(uid.equals(id) && upass.equals(pass)) {
			System.out.println("valid credentials.");
		}
		else
		{
			System.out.println("Invalid credentials.");
		}
		
		sc.close();
	}

}
