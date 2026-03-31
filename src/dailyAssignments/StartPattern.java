package dailyAssignments;

import java.util.Scanner;

public class StartPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		//int num=sc.nextInt();
		int num=5;
		for(int i=num;i>=1;i--)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
		
		
	}

}
