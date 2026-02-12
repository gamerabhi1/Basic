package Baisc_Code;

public class PrimeNumber 
{

	public static void main(String [] args)
	{
		int n=5;
		boolean flag=true;
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0)
			{
				flag=false;
				break;
			}	
		}
		if(flag)
			System.out.print("is prime");
		else
			System.out.print("is not prime ");
	}
}
