package Baisc_Code;

public class NeonNumber 
{
	public static void main(String [] args)
	{
		int n=11;
		int sum=0;
		int sq=n*n;
		while(sq>0)
		{
			int d=sq%10;
			sum+=d;
			sq/=10;
		}
		if(sum==n)
			System.out.println("neon Number");
		else
			System.out.println("not");
	}

}
