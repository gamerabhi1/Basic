package Baisc_Code;

import java.util.Arrays;

public class Anagram {
	public static void main(String[] args) {
		String s1="care";
		String s2="race";
		if(isAnagram(s1,s2))
		{
			System.out.println("anagram");
		}
		else
			System.out.println("not");
	}
//	public static boolean isAnagram(String s1,String s2)
//	{
//		s1=s1.toLowerCase();
//		s2=s2.toLowerCase();
//		while(true)
//		{
//		if(s1.length()!=s2.length())
//			return false;
//		else if(s1.length()==0 && s2.length()==0)
//			return true;
//		char ch=s1.charAt(0);
//		s1=s1.replace(ch+"","");
//		s2=s2.replace(ch+"","");
//		}
//	}
	
public static boolean isAnagram(String s1,String s2)
{
	if(s1.length()!=s2.length())
		return false;
	char[] ch1=s1.toCharArray();
	char [] ch2=s2.toCharArray();
	Arrays.sort(ch1);
	Arrays.sort(ch2);
	return Arrays.equals(ch1, ch2);
}
}
