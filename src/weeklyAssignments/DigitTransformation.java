import java.util.Scanner;

public class DigitTransformation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();

        int position = 1;
        int result = 0;
        int multiplier = 1;

        while (num > 0) 
        {

            int digit = num % 10;
            
            int newDigit;

            if (position % 2 != 0) 
            { 
                if (digit <= 4) 
                {
                    newDigit = digit * 2;
                } 
                else 
                {
                    newDigit = digit;
                }
            } 
            else 
            { 
                newDigit = 1;
            }

        
            result = result + (newDigit * multiplier);
            multiplier = multiplier * 10;

            num = num / 10;
            position++;
        } 

        System.out.println("Transformed Number: " + result);

        sc.close();
    }
}