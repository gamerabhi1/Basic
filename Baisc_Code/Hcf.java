package Baisc_Code;

public class Hcf {

	public static void main(String[] args) {
		int a=10;
		int b=30;
		int n=a<b ? a:b;
		int i=n;
		while(true)
		{
			if(a%n==0 && b%n==0)
			{
				System.out.println(n);
				break;
			}
			n-=i;
		}
		System.out.println(n);
		

	}

}
