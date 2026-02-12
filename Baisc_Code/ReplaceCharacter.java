package Baisc_Code;

public class ReplaceCharacter {
	public static void main(String[] args) {
		System.out.println(cRemove("amaran"));
	}
	static int constant(String s)
	{
		String cs="aeiouAEIOU";
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			if(!cs.contains(s.charAt(i)+" "))
				count++;
		}
		return count;
	}
	static String cRemove(String s)
	{
		if(constant(s)<3)
			return s;
		char [] ch=s.toCharArray();
		String chk="aeiouAEIOU";
		for(int i=0;i<ch.length;i++)
		{
			if(!chk.contains(ch[i]+" "))
				ch[i]='_';
		}
		return new String (ch);
	}
}
