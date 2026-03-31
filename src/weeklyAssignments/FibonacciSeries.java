package weeklyAssignments;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int temp=0;
		int a=0;
		int b=1;
		
		System.out.print(a+" "+b+" ");	
		for(int i=1;i<=num-2;i++)
		{	
			temp=a+b;
			System.out.print(temp+" ");
			a=b;
			b=temp;
		}
		
	}

}
