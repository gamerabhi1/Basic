package Baisc_Code;

public class Fibbonacci 
{
	public static void main(String[] args)
	{
		int n=15;
		int a=0,b=1,c=0;
		for(int i=1;i<=n;i++)
		{
			System.out.print(a+" ");
			c=a+b;
			a=b;
			b=c;
		}
		
	}

}
