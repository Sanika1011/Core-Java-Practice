package Java_Basics_by_Priyankamaam;

public class Count_of_digit {

	public static void main(String[] args) 
	{
//		int num=512465;
//		int rem;
//		int count=0;
//		while(num>0)
//		{
//			rem=num%10;
//			count++;
//			num=num/10;
//		}
//		System.out.println("Count of digit: "+count);
		
		
		int num = 34339833;
		int temp=num;
		int rem;
		int count=0;
		while(num>0)
		{
			rem=num%10;
			if(rem==3)
			{
				count++;
			}
			num=num/10;
		}
		System.out.println("count of 3 in number is: "+count);
	}

}
