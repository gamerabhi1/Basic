package Baisc_Code;

public class Panagram {

	public static void main(String[] args) {
		String s="A quick brown fox jump over the lazy dog";
		if(ispanagram(s))
			System.out.println("panagram");
		else
			System.out.println("not");

	}
	static boolean ispanagram(String s1)
	{
		if(s1.length()< 26)
			return false;
		s1.toLowerCase();
		String s2="abcdefghijklmnopqrstuvwxyz";
		for(int i=0;i<s1.length();i++)
		{
			char ch=s2.charAt(i);
			if(!s2.contains(s1.valueOf(ch)))
			{
				return false;
			}
			
		}
		return true;
	}

}
