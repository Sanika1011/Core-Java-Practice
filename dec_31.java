package Java_Basics_by_Priyankamaam;

import java.util.Scanner;

public class dec_31 {

	public static void main(String[] args) {
		
		
		//conversion from year -> month -> week -> day
		//int days = 700;
		
		
//		int year = days / 365;
//		System.out.println("Year: "+year);
//		int rem = days % 365;
//		System.out.println("rem: "+rem);
//		int month = rem / 30;
//		System.out.println("month: "+month);
//		int rem2 = rem % 30;
//		System.out.println("rem2: "+rem2);
//		int week = rem2 / 7;
//		System.out.println("week: "+week);
//		int rem3 = rem2 % 7;
//		System.out.println("rem3: "+rem3);
//		int day = rem3 % 7;
//		System.out.println("days: "+day);
		
		
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter any number of days: ");
		int days=sc.nextInt();
		
//		int year = days / 365;
//		System.out.println("Year: "+year);
//		int rem = days % 365;
//		System.out.println("rem: "+rem);
//		int month = rem / 30;
//		System.out.println("month: "+month);
//		int rem2 = rem % 30;
//		System.out.println("rem2: "+rem2);
//		int week = rem2 / 7;
//		System.out.println("week: "+week);
//		int rem3 = rem2 % 7;
//		System.out.println("rem3: "+rem3);
//		int day = rem3 % 7;
//		System.out.println("days: "+day);
		
		
		int year = days / 365;
		System.out.println("Year: "+year);
		int month = (days % 365) / 30;
		System.out.println("Month: "+month);
		int week = ((days % 365) % 30) / 7;
		System.out.println("Weeks: "+week);
		int day = ((days % 365) % 30) % 7;
		System.out.println("Days: "+day);
	}

}
