package Basics_by_JanhaviMaam;

public class problem_stmt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int weight = 9000;
//		
//		if(weight > 0 && weight <= 2000)
//		{
//			System.out.println("Time estimate : 25mins");
//		}
//		else if(weight >= 2001 && weight <= 4000)
//		{
//			System.out.println("Time estimate : 35mins");
//		}
//		else if(weight > 4001 && weight < 7000)
//		{
//			System.out.println("Time estimate : 35mins");
//		}
//		else
//		{
//			System.out.println("Invalid input..");
//		}
		
		
		int age = 50;
		
		if(age > 0 && age <= 5 || age >80)
		{
			System.out.println("ticket : 0rs");
		}
		else if(age > 5 && age <= 12 || age > 65)
		{
			System.out.println("ticket : 50rs");
		}
		else if(age > 12 && age < 65)
		{
			System.out.println("ticket : 100rs");
		}
		else
		{
			System.out.println("can not determine.....");
		}
		
		
//		marks
//		<35 fail
//		>=35 && <=50 pass class
//		>=51 && <=60 2nd class
//		>60 <=70 1st class
//		>=70 distinction
		
		int marks = 70;
		
		if(marks < 35)
		{
			System.out.println("Fail");
		}
		else if(marks>=35 && marks<=50)
		{
			System.out.println("Pass");
		}
		else if(marks>=51 && marks<=60)
		{
			System.out.println("2nd class");
		}
		else if(marks>60 && marks<=70)
		{
			System.out.println("1st class");
		}
		else {
			System.out.println("distinction");
		}
	}

}
