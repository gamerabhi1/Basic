package Baisc_Code;

public class WordCount {
	public static void main(String[] args) {
		String s="cat cat mat bat fat rat";
		String [] str=s.split(" ");
		for(int i=0;i<str.length;i++)
		{
			int count=1;
			if(str[i]==" ")
				continue;
			for(int j=i+1;j<str.length;j++)
			{
				if(str[i].equals(str[j]))
					{
					count++;
					str[j]=" ";
					
					
					}
			}
			System.out.print(str[i]+" "+count);
		}
		
	}
}
