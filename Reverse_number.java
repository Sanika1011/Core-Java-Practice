package Java_Basics_by_Priyankamaam;

public class Reverse_number {

	public static void main(String[] args) 
	{
		int num=121;
		int temp=num;
		int rem;
		int rev = 0;//7 //76 // 765
		System.out.println("original num: "+num);
		while(num>0) //567>0t //56>0t //5>0t //0>0f
		{
			rem = num % 10;
			//rem=567%10->7
			//rem=56%10->6
			//rem=5%10->5
			rev = rev*10+rem;
			//rev=0*10+7->7
			//rev=7*10+6->76
			//rev=76*10+5->765
			num = num/10;
			//num=567/10->56
			//num=56/10->5
			//num=5/10->0
		}
		System.out.println("Reversed no.: "+rev);
		if(temp == rev)
		{
			System.out.println("palindrome");
		}
		else
		{
			System.out.println("not");
		}
	}

}
