package Basics_by_JanhaviMaam;

import java.util.Scanner;

public class Arrow_oprtr_Switch {

	public static void main(String[] args) 
	{
		//switch using arrow(->) operator
		//return values
		//we always have to take a memory to store the return value
		//it has no "break"
		//uses "->" after case
		//";" after last cases bracket
//				String season = switch(num)
//				{
//				case 2,3,4,5->"Summer";
//				case 6,7,8,9->"Rainy";
//				case 10,11,12,1->"Winter";
//				default->"plz enter number from 1-12";
//				};
//				System.out.println("Season is: "+season);
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter rating for the movie:");
		int rate = sc.nextInt();
		
		String urate = switch(rate)
		{
		case 1->"very poor";
		case 2->"poor";
		case 3->"Average";
		case 4->"Good";
		case 5->"Excellent";
		default->"invalid rating";
		};
		
		System.out.println("Rating for the movie is: "+urate);
		sc.close();
	}

}
