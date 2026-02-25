package Java_Basics_by_Priyankamaam;

public class For_loop {

	public static void main(String[] args) 
	{
//		for(int i=1;i<=5;i++) //i=1 1<=5
//		{
//			System.out.println("Hello");
//		}
//		
//		//print 1 to 10
//		for(int i=1;i<=10;i++)
//		{
//			System.out.print(i+" ");
//		}
//		
//		for(int i=10;i>=1;i--)
//		{
//			System.out.print(i+" ");
//		}
		
		
//		for(int i=1;i<=10;i++)
//		{
//			System.out.println("5"+"*"+i+"="+5*i);
//		}
//		
//		System.out.print("even: ");
//		for(int i=1;i<=100;i++)
//		{
//			if(i%2==0)
//			{
//				
//				System.out.print(i+" ");
//			}
//		}
//		System.out.println();
//		System.out.print("odd: ");
//		for(int i=1;i<=100;i++)
//		{
//			if(i%2!=0)
//			{
//				System.out.print(i+" ");
//			}
//		}
//	
		
		int sum=0;//1//3//6//10//15
		for(int i=1;i<=5;i++) //1<=5 2<=5 3<=5 4<=5 5<=5 6<=6f
		{
			sum=sum+i;
			//sum=0+1->1
			//sum=1+2->3
			//sum=3+3->6
			//sum=6+4->10
			//sum=10+5->15
		}
		System.out.println(sum);
		
	}
}