package Baisc_Code;

public class PerfectNumber
{
	public static void main(String [] args)
	{
		int n=6;
		int sum=0;
		for(int i=1;i<=n/2;i++)
		{
			if(n%i==0)
			{
				sum+=i;
				break;
				
			}
		}
		if(n==sum)
			System.out.print("perfect number:");
		else
			System.out.print("not");
	}

}
