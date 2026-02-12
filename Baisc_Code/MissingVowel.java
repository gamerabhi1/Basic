package Baisc_Code;

public class MissingVowel {

    public static void main(String [] args)
    {
        String s1 = "aeiouAEIOU";
        String s2 = "indiaINDIA";
        for (int i = 0; i < s1.length(); i++)
        {
            char ch = s1.charAt(i);
            if (!s2.contains(String.valueOf(ch)))
                System.out.print(ch+" ");
        }
    }
}
