package Basics_by_JanhaviMaam;

public class ternary_op {

	public static void main(String[] args) {
		
//		int marks = 56;
//		String ans = (marks > 35) ? "Pass" : "Fail";
//		System.out.println("Result is: "+ ans);
//		
//		String ans1 = (marks % 2==0) ? "Even" : "Odd";
//		System.out.println("Number is: "+ans1);
		
		int age = 20;
		String ans2 = (age >= 18) ? "can vote" : "can not vote";
		System.out.println("Number is: "+ans2);
		
//		int num1=20,num2=30;
//		int result = (num1>num2) ? num1 : num2;
//		System.out.println("Max number: "+result);
		
//		int num1=20,num2=30,num3=50;
//		int result = (num1>num2 && num1>num3) ? num1 
//				: (num2>num1 && num2>num3) ? num2: num3; 
//		System.out.println("Max number: "+result);
		
		int marks = 90;
		String result = (marks >= 35) ? "pass class" :
				(marks > 50 && marks <= 60) ? "second class" :
					(marks > 60 && marks <= 70) ? "first class" : "distinction";
		System.out.println("Result is: "+result);
		
		char ch ='$';
		int n1 = 3;
		int n2 = 4;
		int result1 = (ch=='+')?n1+n2:
			(ch=='*')? n1*n2 : 
				(ch=='/')?n1/n2 :
					(ch=='%')? n1%n2 : n1-n2;
		System.out.println("result: "+result1);
	}

}
