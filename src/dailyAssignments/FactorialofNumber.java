package dailyAssignments;

import java.util.Scanner;

public class FactorialofNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		int num=sc.nextInt();
		int i;
		int fact=1;
		for(i=num;i>=1;i--)
		{
			fact=fact*i;
		}
		
		System.out.println("Factorial of a Number :"+ num+" is "+fact);
		
	}

}
