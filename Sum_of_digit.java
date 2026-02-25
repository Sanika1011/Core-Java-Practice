package Java_Basics_by_Priyankamaam;

public class Sum_of_digit {

	public static void main(String[] args) 
	{
		
		int num=678;
		int rem;
		int sum=0;//8 //15 //21
		while(num>0) //678>0 67>0 6>0 0>0F
		{
			 rem = num%10;
			 //rem = 678%10 -> 8
			 //rem = 67%10 -> 7
			 //rem = 6%10 -> 6
			 sum = sum+rem;
			 //sum = 0+8 -> 8
			 //sum = 8+7 -> 15
			 //sum = 15+6 -> 21
			 num=num/10;
			 //num=678/10 -> 67
			 //num=67/10 -> 6
			 //num=6/10 -> 0
		}
		System.out.println(sum); //21

	}

}
