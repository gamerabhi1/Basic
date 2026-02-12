package Baisc_Code;

import java.util.Scanner;
public class ArmStrong {

	public static void main(String[] args) {
//		Scanner sobjr=new Scanner(System.in);
//		System.out.println("enter your number:");
//		int n=sobjr.nextInt();
		int n=153;
		int m=n;
		int count=0;
		int sum=0;
		int prod=1;
		while(n>0)
		{
			count++;
			n/=10;
		}
		m=n;
		while(n>0)
		{
			
			int d=n%10;
			prod=1;
			for(int i=1;i<=count;i++)
			{
				prod*=d;
			}
			sum+=prod;
			n/=10;
		}
		System.out.println(sum);
		System.out.println(count);
//		if(sum==prod)
//			System.out.println("ArmStrong");
//		else
//			System.out.println("not");

	}

}
