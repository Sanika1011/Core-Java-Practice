package Java_Basics_by_Priyankamaam;

public class Do_while_loop {

	public static void main(String[] args)
	{
		int i=1;
		do {
			System.out.println("hello");
			i++;
		} while(i<=5);
		
		
		
		//1 to 10
		
		int j=1;
		System.out.println("1 to 10:");
		do {
			System.out.print(j+" ");
			j++;
		}while(j<=10);
		
		System.out.println();
		
		//10 to 1
		int k=10;
		System.out.println("10 to 1:");
		do {
			System.out.print(k+" ");
			k--;
		}while(k>=1);
		
		System.out.println();
		
		//sum of 1 to 10 -> 55
		int p=1;
		int sum=0;
		System.out.print("sum of 1 to 10: ");
		do {
			sum=sum+p;
			p++;
		}while(p<=10);
		System.out.print(sum);
	}

}
