package weeklyAssignments;

import java.util.Scanner;

public class PrimeFactorsofaNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number: ");
		int n = sc.nextInt();

		System.out.print("Prime Factors: ");

		for (int i = 2; i <= n; i++) {

			// Break condition
			if (i > n / 2) {
				break;
			}

			if (n % i == 0) 
			{

				int count = 0;

				for (int j = 1; j <= i; j++) {
					if (i % j == 0) {
						count++;
					}
				}

				if (count == 2) {
					System.out.print(i + " ");
				}
			}
		}

	}

}
