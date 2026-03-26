package dailyAssignments;

public class ArmstrongNumberChecker {

	public static void main(String[] args) {
		
		int num=153;
		int OriginalNum=num;
		int value=0;
		
		while(num>0)
		{
			int lstnum=num%10;
			value=value+(lstnum*lstnum*lstnum);
			num=num/10;
		}
		System.out.println(value);
		
		if(value==OriginalNum)
		{
			System.out.println(value+" is Armstrong Number");
		}
		else
		{
			System.out.println("Not a Armstrong Number");
		}
	}

}
