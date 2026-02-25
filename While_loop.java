package Java_Basics_by_Priyankamaam;

public class While_loop {

	public static void main(String[] args) 
	{
		//syntax:
		//initialize;
		//while(condition) {
		//	statement to execute;
		//	update;
		//}
//		int i=1;
//		while(i<=5)
//		{
//			System.out.println("hello");
//			i++;
//		}
		int p=1;
		while(p<=10)
		{
			System.out.print(p+" ");
			p++;
		}
		
		System.out.println();
		
		int j=10;
		while(j>=1)
		{
			System.out.print(j+" ");
			j--;
		}
		
		
		System.out.println();
		
		int k = 1;
		int sum=0;
		while(k<=10)
		{
			sum=sum+k;
			k++;
		}
		System.out.println("Sum of 1 to 10 is: "+sum);

		
		int num=362473;
		while(num>0)
		{
			System.out.println(num%10);
			num=num/10;
		}
	}

}
