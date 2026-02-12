package Baisc_Code;

public class PrimePalandrome {

	public static boolean isPrime(int n)
	{
		boolean flag=true;
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0)
			{
				flag=false;
				break;
			}
			
		}
		return true;
	}
	public static  boolean isPali(int n)
	{
		int m=n;
		int rev=0;
		while(n>0)
		{
			int d=n%10;
			rev=rev*10+d;
			n/=10;
		}
		if(m==rev)
			return true;
		else
			return false;
	}
	public static void main(String[] args) {
		int n=151;
		if(isPrime(n) && isPali(n))
			System.out.println("prime palandrome");
		else
			System.out.println("not");
	}
}
