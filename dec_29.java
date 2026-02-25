package Java_Basics_by_Priyankamaam;

import java.util.Scanner;

public class dec_29 {

	public static void main(String[] args) {
		//area and perimeter of circle
		//area=pi*r*r
		//peri=2*pi*r
//		double pi = 3.14;
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter radius of circle:");
//		float r = sc.nextFloat();
//		
//		double area=pi*r*r;
//		double perimeter =2*pi*r;
//		
//		System.out.println("Area of circle: "+area);
//		System.out.println("Perimeter of circle: "+perimeter);
		
		
		//area and peri of rectangle
		//area= l*b
		//peri= 2*(l+b)
		
//		Scanner sr = new Scanner(System.in);
//		System.out.println("Enter Length:");
//		float l = sr.nextFloat();
//		System.out.println("Enter Breadh:");
//		float b = sr.nextFloat();
//		
//		float area = l*b;
//		float perimeter = 2*(l+b);
//		
//		System.out.println("Area of rectangle: "+area);
//		System.out.println("Perimeter of rectangle: "+perimeter);
		
		//area of equilateral triangle
		//area = 1.73*a*a/4
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a:");
		float a = sc.nextFloat();
		
		double area = 1.73*a*a/4;
		
		System.out.println("Area of equilateral triangle: "+area);
		
		sc.close();
	}
}
