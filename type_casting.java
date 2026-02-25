package Basics_by_JanhaviMaam;

public class type_casting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//narrowing(explicit type casting)
		double d = 100.23;
		long l = (long)d; //explicit type casting required
		int i = (int)l; //explicit type casting required
		
		System.out.println("double value: "+d);
		System.out.println("long value: "+l);
		System.out.println("int value: "+i);
		
		
		System.out.println();
		
		//widening(implicit type casting)
		int in = 100;
		long lng = in; //no explicit type casting required
		double dbl = lng; //no explicit type casting required
		
		System.out.println("Int vale: "+in);
		System.out.println("Long value: "+lng);
		System.out.println("Double value: "+dbl);
		
		//hw->see ascii code
		int x=65;
		char ch=(char)x;
		System.out.println("char is: "+ch);
		
		char a='A';
		int b=(int)a;
		System.out.println("Int is: "+b);
		
	}

}
