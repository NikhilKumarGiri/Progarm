package stringProgram;

public class CharacterCountWithoutCollection {
	public static void main(String args[])
	{
		String s="abcabcqweaoo";
		char []ch=s.toCharArray();
		// Outer loop picks each character
		for(int i=0;i<ch.length;i++)
		{
			// Initially count is 1 for current character
			int count=1;
			// Step 4: Check whether current character
            // is already counted (marked as 'O')
			if(ch[i]=='O')
			{
                // Skip already counted character

				continue;
			}
			// Step 5: Inner loop compares current character
            // with all the remaining characters
			for(int j=i+1;j<ch.length;j++)
			{
				// Step 6: Check whether characters are equal
				if(ch[i]==ch[j])
				{
					count++;
					 // Mark duplicate character as 'O'
                    // so it will not be counted again 
					ch[j]='O';
				}
			}
			System.out.println(ch[i]+" "+count);
		}
	
	}

}
