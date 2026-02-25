package Basics_by_JanhaviMaam;

public class Pre_post_incre_decre_op {

	public static void main(String[] args) 
	{
		int num1=10,num2=20;
		
		int post_inc=num1++;
		System.out.println(post_inc); //10
		System.out.println(num1); //11
		
		int pre_inc=++num1;
		System.out.println(pre_inc); //12
		System.out.println(num1);//12
		
		int post_dec=num2--;
		System.out.println(post_dec);//20
		System.out.println(num2);//19
		
		int pre_dec=--num2;
		System.out.println(pre_dec);//18
		System.out.println(num2);//18
	}

}
