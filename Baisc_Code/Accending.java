package Baisc_Code;

public class Accending {
	public static void main(String[] args) {
		String s="bcdabc";
		char [] ch=s.toCharArray();
		String s2="";
		for(int i=0;i<ch.length;i++)
		{
			for(int j=i+1;j<ch.length;j++)
			{
				if(ch[i]>ch[j])
				{
					char temp=ch[i];
					ch[i]=ch[j];
					ch[j]=temp;
				}
			}
			s2+=ch[i];
		}
		System.out.println(ch);
		
	}
}
