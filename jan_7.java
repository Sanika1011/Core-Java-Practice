package Java_Basics_by_Priyankamaam;

public class jan_7 {

	public static void main(String[] args) 
	{
		//print numbers that ends with "5"
//		for(int i=1;i<=100;i++)
//		{
//			if(i % 10 == 5)
//			{
//				System.out.println(i);
//			}
//		}
		
		//this code require 16 bytes
//		int num = 123;
//		System.out.println(num%10); //123%10-->3
//		int num1 = num/10; //123/10-->12
//		System.out.println(num1%10); //2
//		int num2 = num1/10; //1
//		System.out.println(num2%10); //1
//		num = num/10; //0
//		System.out.println(num%10); //0
		
		
		//this code require only 4 bytes
//		int num = 123;
//		System.out.println(num%10); //123%10-->3
//		num = num/10; //123/10-->12
//		System.out.println(num%10); //2
//		num = num/10; //1
//		System.out.println(num%10); //1
//		num = num/10; //0
//		System.out.println(num%10); //0
		
		
		int num=362473;
		while(num>0)
		{
			System.out.println(num%10);
			num=num/10;
		}
	}

}
